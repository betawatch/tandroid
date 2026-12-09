// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum o4c extends g5c {
    public o4c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            q2cVar.c = g5c.t0;
            return;
        }
        if (d == '\"') {
            q2cVar.m(this);
            q2cVar.c = g5c.u0;
            return;
        }
        if (d == '\'') {
            q2cVar.m(this);
            q2cVar.c = g5c.v0;
            return;
        }
        b3c b3cVar = g5c.a;
        if (d == '>') {
            q2cVar.m(this);
            q2cVar.j();
            q2cVar.c = b3cVar;
        } else if (d != 65535) {
            q2cVar.m(this);
            q2cVar.c = g5c.D0;
        } else {
            q2cVar.l(this);
            q2cVar.j();
            q2cVar.c = b3cVar;
        }
    }
}
