// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum egc extends rhc {
    public egc() {
        super("AfterAttributeName", 35);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        dgc dgcVar = rhc.b0;
        if (d == 0) {
            bfcVar.m(this);
            bfcVar.i.u((char) 65533);
            bfcVar.c = dgcVar;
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
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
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
                        bfcVar.i.A();
                        on1Var.q();
                        bfcVar.c = dgcVar;
                        break;
                }
                return;
            }
            bfcVar.m(this);
            bfcVar.i.A();
            bfcVar.i.u(d);
            bfcVar.c = dgcVar;
        }
    }
}
