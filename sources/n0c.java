// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public enum n0c extends q2c {
    public n0c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override // q2c
    public final void c(a0c a0cVar, jl1 jl1Var) {
        if (!jl1Var.m('-')) {
            a0cVar.c = q2c.f;
        } else {
            a0cVar.f('-');
            a0cVar.a(q2c.N);
        }
    }
}
