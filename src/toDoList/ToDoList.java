package toDoList;

import java.util.ArrayList;
import java.util.Scanner;

public class ToDoList{
	
	public static void listarTarefas(ArrayList<String> tarefas) {
		for(int i = 0; i< tarefas.size(); i++) {
			System.out.println((i+1) + " - " + tarefas.get(i));
		}
	}
	
	public static void main(String[] args) {
		ArrayList<String> tarefas = new ArrayList<>();
		
		Scanner scanner = new Scanner(System.in);
		
		while(true) {
		System.out.printf("=== TO DO LIST ===\n1 - Adicionar tarefa\n2 - Listar tarefas\n3 - Editar\n4 - Remover\n5 - Sair\n");
		System.out.println("Escolha uma opção:");
		
		int opcao = scanner.nextInt();
		scanner.nextLine();
		
		switch(opcao) {
		case 1:
			System.out.println("Digite a tarefa:");
			String novaTarefa = scanner.nextLine();
			tarefas.add(novaTarefa);
			System.out.println("Tarefa adicionada com sucesso!");
			listarTarefas(tarefas);
			break;
		case 2:
			System.out.println("=== TAREFAS ===");
			
			if(tarefas.isEmpty()) {
				System.out.println("Não há tarefas cadastradas.");
			} else {
				listarTarefas(tarefas);
			}			
			System.out.println("\n");
			break;
		case 3:
			if(tarefas.isEmpty()) {
				System.out.println("Não há tarefas.");
			} else {
			System.out.println("Qual tarefa você deseja editar?");
			listarTarefas(tarefas);

			int id = scanner.nextInt();
			scanner.nextLine();
			
			if(id>=1 && id <= tarefas.size()) {
				System.out.println("Escreva a nova tarefa atualizada:\n");
				novaTarefa = scanner.nextLine();
				tarefas.set(id -1, novaTarefa);
				System.out.println("Tarefa atualizada");
			} else {
				System.out.println("id inválido.");
			}
			}
			break;
			
		case 4:
			if(tarefas.isEmpty()) {
				System.out.println("Não há tarefas.");
			} else {
			System.out.println("Qual tarefa você deseja remover?");
			listarTarefas(tarefas);
			int id = scanner.nextInt();
			scanner.nextLine();
			
			if(id>=1 && id <= tarefas.size()) {

				tarefas.remove(id-1);
				System.out.println("Tarefa removida com sucesso!");
			} else {
				System.out.println("Insira um id válido.");
			}
			}
			
			break;
			
		case 5:
			scanner.close();
			System.out.println("Você saiu.");
			return;
		default:
			System.out.println("Opção inválida. Digite uma opção de 1 a 5!");
		}
		}
	}
}