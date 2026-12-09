// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum e5c extends g5c {
    public e5c() {
        super("TagOpen", 7);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == '!') {
            q2cVar.a(g5c.h0);
            return;
        }
        if (i == '/') {
            q2cVar.a(g5c.n);
            return;
        }
        if (i == '?') {
            q2cVar.a(g5c.g0);
            return;
        }
        if (ul1Var.o()) {
            q2cVar.d(true);
            q2cVar.c = g5c.r;
        } else {
            q2cVar.m(this);
            q2cVar.f('<');
            q2cVar.c = g5c.a;
        }
    }
}
