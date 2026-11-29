// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum qzb extends szb {
    public qzb() {
        super("TagOpen", 7);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char i = il1Var.i();
        if (i == '!') {
            cxbVar.a(szb.h0);
            return;
        }
        if (i == '/') {
            cxbVar.a(szb.n);
            return;
        }
        if (i == '?') {
            cxbVar.a(szb.g0);
            return;
        }
        if (il1Var.o()) {
            cxbVar.d(true);
            cxbVar.c = szb.r;
        } else {
            cxbVar.m(this);
            cxbVar.f('<');
            cxbVar.c = szb.a;
        }
    }
}
