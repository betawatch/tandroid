// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum f4c extends g5c {
    public f4c() {
        super("Comment", 46);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        g2c g2cVar = q2cVar.n;
        char i = ul1Var.i();
        if (i == 0) {
            q2cVar.m(this);
            ul1Var.a();
            g2cVar.e.append((char) 65533);
        } else if (i == '-') {
            q2cVar.a(g5c.l0);
        } else {
            if (i != 65535) {
                g2cVar.e.append(ul1Var.g('-', 0));
                return;
            }
            q2cVar.l(this);
            q2cVar.i();
            q2cVar.c = g5c.a;
        }
    }
}
