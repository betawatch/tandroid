// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum h2c extends f4c {
    public h2c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (!jl1Var.o()) {
            p1cVar.h("</");
            p1cVar.c = f4c.L;
            return;
        }
        p1cVar.d(false);
        k1c k1cVar = p1cVar.i;
        char i = jl1Var.i();
        k1cVar.getClass();
        k1cVar.y(String.valueOf(i));
        p1cVar.h.append(jl1Var.i());
        p1cVar.a(f4c.Q);
    }
}
