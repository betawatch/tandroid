// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum rzb extends szb {
    public rzb() {
        super("EndTagOpen", 8);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        boolean j = il1Var.j();
        nxb nxbVar = szb.a;
        if (j) {
            cxbVar.l(this);
            cxbVar.h("</");
            cxbVar.c = nxbVar;
        } else if (il1Var.o()) {
            cxbVar.d(false);
            cxbVar.c = szb.r;
        } else if (il1Var.m('>')) {
            cxbVar.m(this);
            cxbVar.a(nxbVar);
        } else {
            cxbVar.m(this);
            cxbVar.a(szb.g0);
        }
    }
}
