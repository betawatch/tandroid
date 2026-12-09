// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum e3c extends g5c {
    public e3c() {
        super("ScriptDataEscaped", 21);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            q2cVar.l(this);
            q2cVar.c = g5c.a;
            return;
        }
        char i = ul1Var.i();
        if (i == 0) {
            q2cVar.m(this);
            ul1Var.a();
            q2cVar.f((char) 65533);
        } else if (i == '-') {
            q2cVar.f('-');
            q2cVar.a(g5c.M);
        } else if (i != '<') {
            q2cVar.h(ul1Var.g('-', '<', 0));
        } else {
            q2cVar.a(g5c.O);
        }
    }
}
