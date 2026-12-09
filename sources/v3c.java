// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum v3c extends g5c {
    public v3c() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String g = ul1Var.g(g5c.G0);
        int length = g.length();
        l2c l2cVar = q2cVar.i;
        if (length > 0) {
            l2cVar.w(g);
        } else {
            l2cVar.j = true;
        }
        char d = ul1Var.d();
        if (d == 0) {
            q2cVar.m(this);
            q2cVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            q2cVar.c = g5c.e0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                q2cVar.i.v(d);
                return;
            } else {
                q2cVar.l(this);
                q2cVar.c = g5c.a;
                return;
            }
        }
        int[] c = q2cVar.c('\"', true);
        l2c l2cVar2 = q2cVar.i;
        if (c != null) {
            l2cVar2.x(c);
        } else {
            l2cVar2.v('&');
        }
    }
}
