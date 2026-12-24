// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum ngc extends rhc {
    public ngc() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.k("--")) {
            bfcVar.n.s();
            bfcVar.c = rhc.l0;
        } else if (on1Var.l("DOCTYPE")) {
            bfcVar.c = rhc.r0;
        } else if (on1Var.k("[CDATA[")) {
            bfcVar.e();
            bfcVar.c = rhc.H0;
        } else {
            bfcVar.m(this);
            bfcVar.a(rhc.j0);
        }
    }
}
