// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum qhc extends rhc {
    public qhc() {
        super("EndTagOpen", 8);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        boolean j = on1Var.j();
        mfc mfcVar = rhc.a;
        if (j) {
            bfcVar.l(this);
            bfcVar.h("</");
            bfcVar.c = mfcVar;
        } else if (on1Var.o()) {
            bfcVar.d(false);
            bfcVar.c = rhc.r;
        } else if (on1Var.m('>')) {
            bfcVar.m(this);
            bfcVar.a(mfcVar);
        } else {
            bfcVar.m(this);
            bfcVar.a(rhc.j0);
        }
    }
}
