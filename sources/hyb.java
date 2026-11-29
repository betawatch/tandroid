// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum hyb extends szb {
    public hyb() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        String g = il1Var.g(szb.G0);
        int length = g.length();
        xwb xwbVar = cxbVar.i;
        if (length > 0) {
            xwbVar.w(g);
        } else {
            xwbVar.j = true;
        }
        char d = il1Var.d();
        if (d == 0) {
            cxbVar.m(this);
            cxbVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            cxbVar.c = szb.e0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                cxbVar.i.v(d);
                return;
            } else {
                cxbVar.l(this);
                cxbVar.c = szb.a;
                return;
            }
        }
        int[] c = cxbVar.c('\"', true);
        xwb xwbVar2 = cxbVar.i;
        if (c != null) {
            xwbVar2.x(c);
        } else {
            xwbVar2.v('&');
        }
    }
}
