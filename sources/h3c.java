// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum h3c extends g5c {
    public h3c() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            q2cVar.e();
            q2cVar.h.append(ul1Var.i());
            q2cVar.h("<" + ul1Var.i());
            q2cVar.a(g5c.R);
            return;
        }
        if (ul1Var.m('/')) {
            q2cVar.e();
            q2cVar.a(g5c.P);
        } else {
            q2cVar.f('<');
            q2cVar.c = g5c.L;
        }
    }
}
