// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum n3c extends g5c {
    public n3c() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        l3c l3cVar = g5c.S;
        if (d == 0) {
            q2cVar.m(this);
            q2cVar.f((char) 65533);
            q2cVar.c = l3cVar;
        } else if (d == '-') {
            q2cVar.f(d);
            q2cVar.c = g5c.U;
        } else if (d == '<') {
            q2cVar.f(d);
            q2cVar.c = g5c.V;
        } else if (d != 65535) {
            q2cVar.f(d);
            q2cVar.c = l3cVar;
        } else {
            q2cVar.l(this);
            q2cVar.c = g5c.a;
        }
    }
}
