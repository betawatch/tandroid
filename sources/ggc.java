// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum ggc extends rhc {
    public ggc() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        String g = on1Var.g(rhc.J0);
        int length = g.length();
        wec wecVar = bfcVar.i;
        if (length > 0) {
            wecVar.w(g);
        } else {
            wecVar.j = true;
        }
        char d = on1Var.d();
        if (d == 0) {
            bfcVar.m(this);
            bfcVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            bfcVar.c = rhc.h0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                bfcVar.i.v(d);
                return;
            } else {
                bfcVar.l(this);
                bfcVar.c = rhc.a;
                return;
            }
        }
        int[] c = bfcVar.c('\"', true);
        wec wecVar2 = bfcVar.i;
        if (c != null) {
            wecVar2.x(c);
        } else {
            wecVar2.v('&');
        }
    }
}
