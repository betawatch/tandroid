// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum jgc extends rhc {
    public jgc() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        String h = on1Var.h(rhc.L0);
        if (h.length() > 0) {
            bfcVar.i.w(h);
        }
        char d = on1Var.d();
        if (d == 0) {
            bfcVar.m(this);
            bfcVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                mfc mfcVar = rhc.a;
                if (d == 65535) {
                    bfcVar.l(this);
                    bfcVar.c = mfcVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = bfcVar.c('>', true);
                        wec wecVar = bfcVar.i;
                        if (c != null) {
                            wecVar.x(c);
                            return;
                        } else {
                            wecVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case j38.w0 /* 60 */:
                            case j38.x0 /* 61 */:
                                break;
                            case j38.y0 /* 62 */:
                                bfcVar.k();
                                bfcVar.c = mfcVar;
                                break;
                            default:
                                bfcVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            bfcVar.m(this);
            bfcVar.i.v(d);
            return;
        }
        bfcVar.c = rhc.a0;
    }
}
