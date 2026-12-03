// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum i0c extends q2c {
    public i0c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d == '!') {
            a0cVar.h("<!");
            a0cVar.c = q2c.J;
        } else if (d == '/') {
            a0cVar.e();
            a0cVar.c = q2c.H;
        } else {
            a0cVar.h("<");
            jl1Var.q();
            a0cVar.c = q2c.f;
        }
    }
}
