// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum ayb extends szb {
    public ayb() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        xxb xxbVar = szb.S;
        if (d == 0) {
            cxbVar.m(this);
            cxbVar.f((char) 65533);
            cxbVar.c = xxbVar;
            return;
        }
        if (d == '-') {
            cxbVar.f(d);
            return;
        }
        if (d == '<') {
            cxbVar.f(d);
            cxbVar.c = szb.V;
        } else if (d == '>') {
            cxbVar.f(d);
            cxbVar.c = szb.f;
        } else if (d != 65535) {
            cxbVar.f(d);
            cxbVar.c = xxbVar;
        } else {
            cxbVar.l(this);
            cxbVar.c = szb.a;
        }
    }
}
