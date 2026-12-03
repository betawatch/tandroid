// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum q0c extends q2c {
    public q0c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
            return;
        }
        char d = jl1Var.d();
        o0c o0cVar = q2c.L;
        if (d == 0) {
            a0cVar.m(this);
            a0cVar.f((char) 65533);
            a0cVar.c = o0cVar;
        } else {
            if (d == '-') {
                a0cVar.f(d);
                return;
            }
            if (d == '<') {
                a0cVar.c = q2c.O;
            } else if (d != '>') {
                a0cVar.f(d);
                a0cVar.c = o0cVar;
            } else {
                a0cVar.f(d);
                a0cVar.c = q2c.f;
            }
        }
    }
}
