// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum ggc extends hgc {
    public ggc() {
        super("EndTagOpen", 8);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        boolean j = mn1Var.j();
        cec cecVar = hgc.a;
        if (j) {
            rdcVar.l(this);
            rdcVar.h("</");
            rdcVar.c = cecVar;
        } else if (mn1Var.o()) {
            rdcVar.d(false);
            rdcVar.c = hgc.r;
        } else if (mn1Var.m('>')) {
            rdcVar.m(this);
            rdcVar.a(cecVar);
        } else {
            rdcVar.m(this);
            rdcVar.a(hgc.j0);
        }
    }
}
