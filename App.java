// Nome: Yuri Gabriel Carajá de Assunção
// Matrícula: 1261944881

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int opcao = 1;

        while (opcao != 0) {
            System.out.println("=== CONVERSOR DE UNIDADES ===");
            System.out.println("1 - Quilômetros para Milhas");
            System.out.println("2 - Celsius para Fahrenheit");
            System.out.println("3 - Quilogramas para Libras");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a distância em quilômetros: ");
                    double km = scanner.nextDouble();
                    double milhas = km * 0.621371;
                    System.out.println(km + " km = " + milhas + " milhas");
                    break;

                case 2:
                    System.out.print("Digite a temperatura em Celsius: ");
                    double celsius = scanner.nextDouble();
                    double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
                    System.out.println(celsius + "°C = " + fahrenheit + "°F");
                    break;

                case 3:
                    System.out.print("Digite o peso em quilogramas: ");
                    double kg = scanner.nextDouble();
                    double libras = kg * 2.20462;
                    System.out.println(kg + " kg = " + libras + " lb");
                    break;

                case 0:
                    System.out.println("Encerrando. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }
}
