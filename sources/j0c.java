// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum j0c extends q2c {
    public j0c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            a0cVar.d(false);
            a0cVar.c = q2c.I;
        } else {
            a0cVar.h("</");
            a0cVar.c = q2c.f;
        }
    }
}
