// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum m2c extends f4c {
    public m2c() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k2c k2cVar = f4c.S;
        if (d == 0) {
            p1cVar.m(this);
            p1cVar.f((char) 65533);
            p1cVar.c = k2cVar;
        } else if (d == '-') {
            p1cVar.f(d);
            p1cVar.c = f4c.U;
        } else if (d == '<') {
            p1cVar.f(d);
            p1cVar.c = f4c.V;
        } else if (d != 65535) {
            p1cVar.f(d);
            p1cVar.c = k2cVar;
        } else {
            p1cVar.l(this);
            p1cVar.c = f4c.a;
        }
    }
}
