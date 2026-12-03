// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum m1c extends q2c {
    public m1c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.k("--")) {
            a0cVar.n.s();
            a0cVar.c = q2c.i0;
        } else if (jl1Var.l("DOCTYPE")) {
            a0cVar.c = q2c.o0;
        } else if (jl1Var.k("[CDATA[")) {
            a0cVar.e();
            a0cVar.c = q2c.E0;
        } else {
            a0cVar.m(this);
            a0cVar.a(q2c.g0);
        }
    }
}
