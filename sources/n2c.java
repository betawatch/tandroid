// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum n2c extends f4c {
    public n2c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        k2c k2cVar = f4c.S;
        if (d == 0) {
            p1cVar.m(this);
            p1cVar.f((char) 65533);
            p1cVar.c = k2cVar;
            return;
        }
        if (d == '-') {
            p1cVar.f(d);
            return;
        }
        if (d == '<') {
            p1cVar.f(d);
            p1cVar.c = f4c.V;
        } else if (d == '>') {
            p1cVar.f(d);
            p1cVar.c = f4c.f;
        } else if (d != 65535) {
            p1cVar.f(d);
            p1cVar.c = k2cVar;
        } else {
            p1cVar.l(this);
            p1cVar.c = f4c.a;
        }
    }
}
