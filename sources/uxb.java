// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum uxb extends szb {
    public uxb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        if (!il1Var.o()) {
            cxbVar.h("</");
            cxbVar.c = szb.L;
            return;
        }
        cxbVar.d(false);
        xwb xwbVar = cxbVar.i;
        char i = il1Var.i();
        xwbVar.getClass();
        xwbVar.y(String.valueOf(i));
        cxbVar.h.append(il1Var.i());
        cxbVar.a(szb.Q);
    }
}
