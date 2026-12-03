// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum s0c extends q2c {
    public s0c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (!jl1Var.o()) {
            a0cVar.h("</");
            a0cVar.c = q2c.L;
            return;
        }
        a0cVar.d(false);
        vzb vzbVar = a0cVar.i;
        char i = jl1Var.i();
        vzbVar.getClass();
        vzbVar.y(String.valueOf(i));
        a0cVar.h.append(jl1Var.i());
        a0cVar.a(q2c.Q);
    }
}
