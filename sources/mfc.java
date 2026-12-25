// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum mfc extends hgc {
    public mfc() {
        super("BeforeDoctypeName", 51);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        idc idcVar = rdcVar.m;
        boolean o = mn1Var.o();
        nfc nfcVar = hgc.t0;
        if (o) {
            idcVar.s();
            rdcVar.c = nfcVar;
            return;
        }
        char d = mn1Var.d();
        if (d == 0) {
            rdcVar.m(this);
            idcVar.s();
            idcVar.e.append((char) 65533);
            rdcVar.c = nfcVar;
            return;
        }
        if (d != ' ') {
            if (d == 65535) {
                rdcVar.l(this);
                idcVar.s();
                rdcVar.j();
                rdcVar.c = hgc.a;
                return;
            }
            if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                return;
            }
            idcVar.s();
            idcVar.e.append(d);
            rdcVar.c = nfcVar;
        }
    }
}
