// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum hfc extends hgc {
    public hfc() {
        super("CommentEndDash", 47);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        hdc hdcVar = rdcVar.n;
        char d = mn1Var.d();
        gfc gfcVar = hgc.n0;
        if (d == 0) {
            rdcVar.m(this);
            StringBuilder sb = hdcVar.e;
            sb.append('-');
            sb.append((char) 65533);
            rdcVar.c = gfcVar;
            return;
        }
        if (d == '-') {
            rdcVar.c = hgc.p0;
            return;
        }
        if (d == 65535) {
            rdcVar.l(this);
            rdcVar.i();
            rdcVar.c = hgc.a;
        } else {
            StringBuilder sb2 = hdcVar.e;
            sb2.append('-');
            sb2.append(d);
            rdcVar.c = gfcVar;
        }
    }
}
