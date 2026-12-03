// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum k2c extends q2c {
    public k2c() {
        super("BogusDoctype", 65);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        l0c l0cVar = q2c.a;
        if (d == '>') {
            a0cVar.j();
            a0cVar.c = l0cVar;
        } else {
            if (d != 65535) {
                return;
            }
            a0cVar.j();
            a0cVar.c = l0cVar;
        }
    }
}
