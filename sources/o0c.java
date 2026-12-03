// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum o0c extends q2c {
    public o0c() {
        super("ScriptDataEscaped", 21);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
            return;
        }
        char i = jl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            jl1Var.a();
            a0cVar.f((char) 65533);
        } else if (i == '-') {
            a0cVar.f('-');
            a0cVar.a(q2c.M);
        } else if (i != '<') {
            a0cVar.h(jl1Var.g('-', '<', 0));
        } else {
            a0cVar.a(q2c.O);
        }
    }
}
