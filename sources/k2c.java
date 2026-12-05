// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum k2c extends f4c {
    public k2c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char i = jl1Var.i();
        if (i == 0) {
            p1cVar.m(this);
            jl1Var.a();
            p1cVar.f((char) 65533);
        } else if (i == '-') {
            p1cVar.f(i);
            p1cVar.a(f4c.T);
        } else if (i == '<') {
            p1cVar.f(i);
            p1cVar.a(f4c.V);
        } else if (i != 65535) {
            p1cVar.h(jl1Var.g('-', '<', 0));
        } else {
            p1cVar.l(this);
            p1cVar.c = f4c.a;
        }
    }
}
