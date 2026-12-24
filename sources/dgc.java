// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum dgc extends rhc {
    public dgc() {
        super("AttributeName", 34);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        String h = on1Var.h(rhc.K0);
        wec wecVar = bfcVar.i;
        String str = wecVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        wecVar.g = h;
        char d = on1Var.d();
        if (d == 0) {
            bfcVar.m(this);
            bfcVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    bfcVar.c = rhc.i0;
                    return;
                }
                mfc mfcVar = rhc.a;
                if (d == 65535) {
                    bfcVar.l(this);
                    bfcVar.c = mfcVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case j38.w0 /* 60 */:
                            break;
                        case j38.x0 /* 61 */:
                            bfcVar.c = rhc.d0;
                            break;
                        case j38.y0 /* 62 */:
                            bfcVar.k();
                            bfcVar.c = mfcVar;
                            break;
                        default:
                            bfcVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            bfcVar.m(this);
            bfcVar.i.u(d);
            return;
        }
        bfcVar.c = rhc.c0;
    }
}
