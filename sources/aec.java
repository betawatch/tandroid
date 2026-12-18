// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum aec extends lfc {
    public aec() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        String g = qm1Var.g(lfc.J0);
        int length = g.length();
        qcc qccVar = vccVar.i;
        if (length > 0) {
            qccVar.w(g);
        } else {
            qccVar.j = true;
        }
        char d = qm1Var.d();
        if (d == 0) {
            vccVar.m(this);
            vccVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            vccVar.c = lfc.h0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                vccVar.i.v(d);
                return;
            } else {
                vccVar.l(this);
                vccVar.c = lfc.a;
                return;
            }
        }
        int[] c = vccVar.c('\"', true);
        qcc qccVar2 = vccVar.i;
        if (c != null) {
            qccVar2.x(c);
        } else {
            qccVar2.v('&');
        }
    }
}
