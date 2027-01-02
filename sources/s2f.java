// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum s2f extends w3f {
    public s2f() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        if (yk1Var.k("--")) {
            g1fVar.n.s();
            g1fVar.c = w3f.l0;
        } else if (yk1Var.l("DOCTYPE")) {
            g1fVar.c = w3f.r0;
        } else if (yk1Var.k("[CDATA[")) {
            g1fVar.e();
            g1fVar.c = w3f.H0;
        } else {
            g1fVar.m(this);
            g1fVar.a(w3f.j0);
        }
    }
}
