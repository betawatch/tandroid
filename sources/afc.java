// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum afc extends hgc {
    public afc() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        sec secVar = hgc.a0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            rdcVar.c = secVar;
            return;
        }
        if (d == '/') {
            rdcVar.c = hgc.i0;
            return;
        }
        cec cecVar = hgc.a;
        if (d == '>') {
            rdcVar.k();
            rdcVar.c = cecVar;
        } else if (d == 65535) {
            rdcVar.l(this);
            rdcVar.c = cecVar;
        } else {
            rdcVar.m(this);
            mn1Var.q();
            rdcVar.c = secVar;
        }
    }
}
