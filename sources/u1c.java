// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum u1c extends q2c {
    public u1c() {
        super("Doctype", 50);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        v1c v1cVar = q2c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            a0cVar.c = v1cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                a0cVar.m(this);
                a0cVar.c = v1cVar;
                return;
            }
            a0cVar.l(this);
        }
        a0cVar.m(this);
        a0cVar.m.s();
        a0cVar.j();
        a0cVar.c = q2c.a;
    }
}
