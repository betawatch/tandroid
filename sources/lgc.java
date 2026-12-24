// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum lgc extends rhc {
    public lgc() {
        super("SelfClosingStartTag", 41);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        char d = on1Var.d();
        mfc mfcVar = rhc.a;
        if (d == '>') {
            bfcVar.i.l = true;
            bfcVar.k();
            bfcVar.c = mfcVar;
        } else if (d == 65535) {
            bfcVar.l(this);
            bfcVar.c = mfcVar;
        } else {
            bfcVar.m(this);
            on1Var.q();
            bfcVar.c = rhc.a0;
        }
    }
}
