// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum nfc extends hgc {
    public nfc() {
        super("DoctypeName", 52);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        idc idcVar = rdcVar.m;
        if (mn1Var.o()) {
            idcVar.e.append(mn1Var.e());
            return;
        }
        char d = mn1Var.d();
        if (d == 0) {
            rdcVar.m(this);
            idcVar.e.append((char) 65533);
            return;
        }
        if (d != ' ') {
            cec cecVar = hgc.a;
            if (d == '>') {
                rdcVar.j();
                rdcVar.c = cecVar;
                return;
            } else if (d == 65535) {
                rdcVar.l(this);
                rdcVar.j();
                rdcVar.c = cecVar;
                return;
            } else if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                idcVar.e.append(d);
                return;
            }
        }
        rdcVar.c = hgc.u0;
    }
}
