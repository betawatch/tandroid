// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum qxb extends szb {
    public qxb() {
        super("ScriptDataEscaped", 21);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.j()) {
            cxbVar.l(this);
            cxbVar.c = szb.a;
            return;
        }
        char i = il1Var.i();
        if (i == 0) {
            cxbVar.m(this);
            il1Var.a();
            cxbVar.f((char) 65533);
        } else if (i == '-') {
            cxbVar.f('-');
            cxbVar.a(szb.M);
        } else if (i != '<') {
            cxbVar.h(il1Var.g('-', '<', 0));
        } else {
            cxbVar.a(szb.O);
        }
    }
}
