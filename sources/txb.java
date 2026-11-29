// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum txb extends szb {
    public txb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.o()) {
            cxbVar.e();
            cxbVar.h.append(il1Var.i());
            cxbVar.h("<" + il1Var.i());
            cxbVar.a(szb.R);
            return;
        }
        if (il1Var.m('/')) {
            cxbVar.e();
            cxbVar.a(szb.P);
        } else {
            cxbVar.f('<');
            cxbVar.c = szb.L;
        }
    }
}
