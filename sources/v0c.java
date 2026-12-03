// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum v0c extends q2c {
    public v0c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i == 0) {
            a0cVar.m(this);
            jl1Var.a();
            a0cVar.f((char) 65533);
        } else if (i == '-') {
            a0cVar.f(i);
            a0cVar.a(q2c.T);
        } else if (i == '<') {
            a0cVar.f(i);
            a0cVar.a(q2c.V);
        } else if (i != 65535) {
            a0cVar.h(jl1Var.g('-', '<', 0));
        } else {
            a0cVar.l(this);
            a0cVar.c = q2c.a;
        }
    }
}
