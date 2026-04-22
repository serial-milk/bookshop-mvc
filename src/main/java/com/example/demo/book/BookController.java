package com.example.demo.book;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import ch.qos.logback.core.model.Model;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class BookController {

	private final BookService bookService;
	
	@GetMapping("/list-books")
	public void listAllBooks(Model model) {
		bookService.listAllBooks()
		.stream()
		.forEach(b -> System.out.println(b.getTitle()));
	}
	
}
