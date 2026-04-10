package com.miniprj_ss06.controller;


import com.miniprj_ss06.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> getSampleData() {
        List<Book> list = new ArrayList<>();
        list.add(new Book(1, "Sach1", "A", 250000));
        list.add(new Book(2, "Sach2", "B", 350000));
        list.add(new Book(3, "Sach3", "C", 400000));
        list.add(new Book(4, "Sach4", "D", 500000));
        return list;
    }

    @GetMapping
    public String listBooks(Model model) {
        model.addAttribute("books", getSampleData());
        model.addAttribute("title", "Danh sách thư viện sách");
        return "book-list";
    }

    @GetMapping("/{id}")
    public String bookDetail(@PathVariable("id") int id, Model model) {
        Book found = null;
        for (Book b : getSampleData()) {
            if (b.getId() == id) {
                found = b;
                break;
            }
        }

        model.addAttribute("book", found);
        model.addAttribute("title", "Chi tiết sách");
        return "book-detail";
    }
}
