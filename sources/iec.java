// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum iec extends hgc {
    public iec() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.o()) {
            rdcVar.e();
            rdcVar.h.append(mn1Var.i());
            rdcVar.h("<" + mn1Var.i());
            rdcVar.a(hgc.U);
            return;
        }
        if (mn1Var.m('/')) {
            rdcVar.e();
            rdcVar.a(hgc.S);
        } else {
            rdcVar.f('<');
            rdcVar.c = hgc.O;
        }
    }
}
