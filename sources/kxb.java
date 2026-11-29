// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum kxb extends szb {
    public kxb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        if (d == '!') {
            cxbVar.h("<!");
            cxbVar.c = szb.J;
        } else if (d == '/') {
            cxbVar.e();
            cxbVar.c = szb.H;
        } else {
            cxbVar.h("<");
            il1Var.q();
            cxbVar.c = szb.f;
        }
    }
}
