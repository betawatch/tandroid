// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum lxb extends szb {
    public lxb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.o()) {
            cxbVar.d(false);
            cxbVar.c = szb.I;
        } else {
            cxbVar.h("</");
            cxbVar.c = szb.f;
        }
    }
}
