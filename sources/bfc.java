// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum bfc extends hgc {
    public bfc() {
        super("SelfClosingStartTag", 41);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        cec cecVar = hgc.a;
        if (d == '>') {
            rdcVar.i.l = true;
            rdcVar.k();
            rdcVar.c = cecVar;
        } else if (d == 65535) {
            rdcVar.l(this);
            rdcVar.c = cecVar;
        } else {
            rdcVar.m(this);
            mn1Var.q();
            rdcVar.c = hgc.a0;
        }
    }
}
