// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum ffc extends rhc {
    public ffc() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(bfc bfcVar, on1 on1Var) {
        bfcVar.h("</".concat(bfcVar.h.toString()));
        on1Var.q();
        bfcVar.c = rhc.c;
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.o()) {
            String e = on1Var.e();
            bfcVar.i.y(e);
            bfcVar.h.append(e);
            return;
        }
        char d = on1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (bfcVar.n()) {
                bfcVar.c = rhc.a0;
                return;
            } else {
                e(bfcVar, on1Var);
                return;
            }
        }
        if (d == '/') {
            if (bfcVar.n()) {
                bfcVar.c = rhc.i0;
                return;
            } else {
                e(bfcVar, on1Var);
                return;
            }
        }
        if (d != '>') {
            e(bfcVar, on1Var);
        } else if (!bfcVar.n()) {
            e(bfcVar, on1Var);
        } else {
            bfcVar.k();
            bfcVar.c = rhc.a;
        }
    }
}
