// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum fgc extends rhc {
    public fgc() {
        super("BeforeAttributeValue", 36);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        jgc jgcVar = rhc.g0;
        if (d == 0) {
            bfcVar.m(this);
            bfcVar.i.v((char) 65533);
            bfcVar.c = jgcVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                bfcVar.c = rhc.e0;
                return;
            }
            if (d != '`') {
                mfc mfcVar = rhc.a;
                if (d == 65535) {
                    bfcVar.l(this);
                    bfcVar.k();
                    bfcVar.c = mfcVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    on1Var.q();
                    bfcVar.c = jgcVar;
                    return;
                }
                if (d == '\'') {
                    bfcVar.c = rhc.f0;
                    return;
                }
                switch (d) {
                    case j38.w0 /* 60 */:
                    case j38.x0 /* 61 */:
                        break;
                    case j38.y0 /* 62 */:
                        bfcVar.m(this);
                        bfcVar.k();
                        bfcVar.c = mfcVar;
                        break;
                    default:
                        on1Var.q();
                        bfcVar.c = jgcVar;
                        break;
                }
                return;
            }
            bfcVar.m(this);
            bfcVar.i.v(d);
            bfcVar.c = jgcVar;
        }
    }
}
