// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum lfc extends hgc {
    public lfc() {
        super("Doctype", 50);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        mfc mfcVar = hgc.s0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            rdcVar.c = mfcVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                rdcVar.m(this);
                rdcVar.c = mfcVar;
                return;
            }
            rdcVar.l(this);
        }
        rdcVar.m(this);
        rdcVar.m.s();
        rdcVar.j();
        rdcVar.c = hgc.a;
    }
}
