// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum fgc extends hgc {
    public fgc() {
        super("TagOpen", 7);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char i = mn1Var.i();
        if (i == '!') {
            rdcVar.a(hgc.k0);
            return;
        }
        if (i == '/') {
            rdcVar.a(hgc.n);
            return;
        }
        if (i == '?') {
            rdcVar.a(hgc.j0);
            return;
        }
        if (mn1Var.o()) {
            rdcVar.d(true);
            rdcVar.c = hgc.r;
        } else {
            rdcVar.m(this);
            rdcVar.f('<');
            rdcVar.c = hgc.a;
        }
    }
}
