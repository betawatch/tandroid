// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum oyb extends szb {
    public oyb() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.k("--")) {
            cxbVar.n.s();
            cxbVar.c = szb.i0;
        } else if (il1Var.l("DOCTYPE")) {
            cxbVar.c = szb.o0;
        } else if (il1Var.k("[CDATA[")) {
            cxbVar.e();
            cxbVar.c = szb.E0;
        } else {
            cxbVar.m(this);
            cxbVar.a(szb.g0);
        }
    }
}
