// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum bgc extends hgc {
    public bgc() {
        super("BogusDoctype", 65);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        cec cecVar = hgc.a;
        if (d == '>') {
            rdcVar.j();
            rdcVar.c = cecVar;
        } else {
            if (d != 65535) {
                return;
            }
            rdcVar.j();
            rdcVar.c = cecVar;
        }
    }
}
