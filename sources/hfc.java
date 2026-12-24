// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum hfc extends rhc {
    public hfc() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.o()) {
            bfcVar.d(false);
            bfcVar.c = rhc.I;
        } else {
            bfcVar.h("</");
            bfcVar.c = rhc.e;
        }
    }
}
