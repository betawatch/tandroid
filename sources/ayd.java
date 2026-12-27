// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum ayd extends izd {
    public ayd() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        String h = hn1Var.h(izd.L0);
        if (h.length() > 0) {
            swdVar.i.w(h);
        }
        char d = hn1Var.d();
        if (d == 0) {
            swdVar.m(this);
            swdVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                dxd dxdVar = izd.a;
                if (d == 65535) {
                    swdVar.l(this);
                    swdVar.c = dxdVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = swdVar.c('>', true);
                        nwd nwdVar = swdVar.i;
                        if (c != null) {
                            nwdVar.x(c);
                            return;
                        } else {
                            nwdVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case q28.w0 /* 60 */:
                            case q28.x0 /* 61 */:
                                break;
                            case q28.y0 /* 62 */:
                                swdVar.k();
                                swdVar.c = dxdVar;
                                break;
                            default:
                                swdVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            swdVar.m(this);
            swdVar.i.v(d);
            return;
        }
        swdVar.c = izd.a0;
    }
}
