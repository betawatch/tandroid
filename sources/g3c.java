// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum g3c extends g5c {
    public g3c() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            q2cVar.l(this);
            q2cVar.c = g5c.a;
            return;
        }
        char d = ul1Var.d();
        e3c e3cVar = g5c.L;
        if (d == 0) {
            q2cVar.m(this);
            q2cVar.f((char) 65533);
            q2cVar.c = e3cVar;
        } else {
            if (d == '-') {
                q2cVar.f(d);
                return;
            }
            if (d == '<') {
                q2cVar.c = g5c.O;
            } else if (d != '>') {
                q2cVar.f(d);
                q2cVar.c = e3cVar;
            } else {
                q2cVar.f(d);
                q2cVar.c = g5c.f;
            }
        }
    }
}
