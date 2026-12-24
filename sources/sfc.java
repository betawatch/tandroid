// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum sfc extends rhc {
    public sfc() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        if (on1Var.o()) {
            bfcVar.e();
            bfcVar.h.append(on1Var.i());
            bfcVar.h("<" + on1Var.i());
            bfcVar.a(rhc.U);
            return;
        }
        if (on1Var.m('/')) {
            bfcVar.e();
            bfcVar.a(rhc.S);
        } else {
            bfcVar.f('<');
            bfcVar.c = rhc.O;
        }
    }
}
