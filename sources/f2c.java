// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum f2c extends f4c {
    public f2c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.j()) {
            p1cVar.l(this);
            p1cVar.c = f4c.a;
            return;
        }
        char d = jl1Var.d();
        d2c d2cVar = f4c.L;
        if (d == 0) {
            p1cVar.m(this);
            p1cVar.f((char) 65533);
            p1cVar.c = d2cVar;
        } else {
            if (d == '-') {
                p1cVar.f(d);
                return;
            }
            if (d == '<') {
                p1cVar.c = f4c.O;
            } else if (d != '>') {
                p1cVar.f(d);
                p1cVar.c = d2cVar;
            } else {
                p1cVar.f(d);
                p1cVar.c = f4c.f;
            }
        }
    }
}
