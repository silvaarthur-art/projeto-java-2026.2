package model;

public class Cliente {
    private Integer id;
    private String nome;
    private String telefone;
    private String email;

    public Cliente(Integer id, String nome, String telefone, String email) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
    }

    public String exibirDetalhes() {
        return "[" + id + "] " + nome + " | " + telefone + " | " + email;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }
}