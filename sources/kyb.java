// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum kyb extends szb {
    public kyb() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        String h = il1Var.h(szb.I0);
        if (h.length() > 0) {
            cxbVar.i.w(h);
        }
        char d = il1Var.d();
        if (d == 0) {
            cxbVar.m(this);
            cxbVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                nxb nxbVar = szb.a;
                if (d == 65535) {
                    cxbVar.l(this);
                    cxbVar.c = nxbVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = cxbVar.c('>', true);
                        xwb xwbVar = cxbVar.i;
                        if (c != null) {
                            xwbVar.x(c);
                            return;
                        } else {
                            xwbVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case op7.w0 /* 60 */:
                            case op7.x0 /* 61 */:
                                break;
                            case op7.y0 /* 62 */:
                                cxbVar.k();
                                cxbVar.c = nxbVar;
                                break;
                            default:
                                cxbVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            cxbVar.m(this);
            cxbVar.i.v(d);
            return;
        }
        cxbVar.c = szb.X;
    }
}
