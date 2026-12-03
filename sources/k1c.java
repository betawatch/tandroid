// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum k1c extends q2c {
    public k1c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.i.l = true;
            a0cVar.k();
            a0cVar.c = l0cVar;
        } else if (d == 65535) {
            a0cVar.l(this);
            a0cVar.c = l0cVar;
        } else {
            a0cVar.m(this);
            jl1Var.q();
            a0cVar.c = q2c.X;
        }
    }
}
