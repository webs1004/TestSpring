package com.mnu.exmnu.controller;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.mnu.exmnu.domain.BoardDTO;

@Controller
public class TestController {
	//로그 출력 용
	private static final Logger log =
			LoggerFactory.getLogger(TestController.class);
	
	@GetMapping("/")
	public String mainIndex() {
		log.info("Call Index");
		return "index";
	}
	
	@GetMapping("/Board/exam01")
	public String exam01() {
		log.info("Call exam01");
		return "/Board/exam01";
	}
	
	@GetMapping("/Board/exam02")
	public String exam02(Model model) {
		log.info("Call exam02");
		model.addAttribute("data", "안녕하세요");
		return "/Board/exam02";
	}
	
	@GetMapping("/Board/exam03")
	public String exam03(Model model) {
		log.info("Call exam03");
		
		BoardDTO boardDTO = new BoardDTO();
		boardDTO.setIdx(11);
		boardDTO.setName("김학생");
		boardDTO.setSubject("제목입니다.");
		boardDTO.setContents("내용입니다");
		
		model.addAttribute("boardDTO", boardDTO);
		
		return "/Board/exam03";
	}
	
	@GetMapping("/Board/exam04")
	public String exam04(Model model) {
		log.info("Call exam04");
		
		model.addAttribute("id", "user01");
		model.addAttribute("name", "홍길동");
		model.addAttribute("score", 90);
		model.addAttribute("gender", true);

		return "/Board/exam04";
	}
	
	@GetMapping("/Board/exam05")
	public String exam05(Model model) {
		log.info("Call exam05");
		
		model.addAttribute("id", "user");
		model.addAttribute("score", 90);
		model.addAttribute("gender", true);

		return "/Board/exam05";
	}

	@GetMapping("/Board/exam06")
	public String exam06(Model model) {
		log.info("Call exam06");
		
		model.addAttribute("score", 50);

		return "/Board/exam06";
	}

	@GetMapping("/Board/exam07")
	public String exam07(Model model) {
		log.info("Call exam07");
		List<BoardDTO> list = new ArrayList();
		BoardDTO dto = new BoardDTO();
		dto.setIdx(1);
		dto.setName("김학생");
		list.add(dto);
		
		dto = new BoardDTO();
		dto.setIdx(2);
		dto.setName("이학생");
		list.add(dto);

		dto = new BoardDTO();
		dto.setIdx(3);
		dto.setName("강학생");
		list.add(dto);
		
		model.addAttribute("list", list);

		return "/Board/exam07";
	}

}
