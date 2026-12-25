// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum ffc extends hgc {
    public ffc() {
        super("CommentStartDash", 45);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        hdc hdcVar = rdcVar.n;
        char d = mn1Var.d();
        gfc gfcVar = hgc.n0;
        if (d == 0) {
            rdcVar.m(this);
            hdcVar.e.append((char) 65533);
            rdcVar.c = gfcVar;
            return;
        }
        if (d == '-') {
            rdcVar.c = hgc.m0;
            return;
        }
        cec cecVar = hgc.a;
        if (d == '>') {
            rdcVar.m(this);
            rdcVar.i();
            rdcVar.c = cecVar;
        } else if (d != 65535) {
            hdcVar.e.append(d);
            rdcVar.c = gfcVar;
        } else {
            rdcVar.l(this);
            rdcVar.i();
            rdcVar.c = cecVar;
        }
    }
}
