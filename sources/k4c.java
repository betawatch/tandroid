// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum k4c extends g5c {
    public k4c() {
        super("Doctype", 50);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        l4c l4cVar = g5c.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            q2cVar.c = l4cVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                q2cVar.m(this);
                q2cVar.c = l4cVar;
                return;
            }
            q2cVar.l(this);
        }
        q2cVar.m(this);
        q2cVar.m.s();
        q2cVar.j();
        q2cVar.c = g5c.a;
    }
}
