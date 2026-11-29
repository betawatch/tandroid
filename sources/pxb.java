// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum pxb extends szb {
    public pxb() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        if (!il1Var.m('-')) {
            cxbVar.c = szb.f;
        } else {
            cxbVar.f('-');
            cxbVar.a(szb.N);
        }
    }
}
