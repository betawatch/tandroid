// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum gfc extends hgc {
    public gfc() {
        super("Comment", 46);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        hdc hdcVar = rdcVar.n;
        char i = mn1Var.i();
        if (i == 0) {
            rdcVar.m(this);
            mn1Var.a();
            hdcVar.e.append((char) 65533);
        } else if (i == '-') {
            rdcVar.a(hgc.o0);
        } else {
            if (i != 65535) {
                hdcVar.e.append(mn1Var.g('-', 0));
                return;
            }
            rdcVar.l(this);
            rdcVar.i();
            rdcVar.c = hgc.a;
        }
    }
}
