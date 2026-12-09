// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum a4c extends g5c {
    public a4c() {
        super("SelfClosingStartTag", 41);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        b3c b3cVar = g5c.a;
        if (d == '>') {
            q2cVar.i.l = true;
            q2cVar.k();
            q2cVar.c = b3cVar;
        } else if (d == 65535) {
            q2cVar.l(this);
            q2cVar.c = b3cVar;
        } else {
            q2cVar.m(this);
            ul1Var.q();
            q2cVar.c = g5c.X;
        }
    }
}
