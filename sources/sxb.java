// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum sxb extends szb {
    public sxb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.j()) {
            cxbVar.l(this);
            cxbVar.c = szb.a;
            return;
        }
        char d = il1Var.d();
        qxb qxbVar = szb.L;
        if (d == 0) {
            cxbVar.m(this);
            cxbVar.f((char) 65533);
            cxbVar.c = qxbVar;
        } else {
            if (d == '-') {
                cxbVar.f(d);
                return;
            }
            if (d == '<') {
                cxbVar.c = szb.O;
            } else if (d != '>') {
                cxbVar.f(d);
                cxbVar.c = qxbVar;
            } else {
                cxbVar.f(d);
                cxbVar.c = szb.f;
            }
        }
    }
}
