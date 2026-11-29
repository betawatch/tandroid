// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum lyb extends szb {
    public lyb() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        dyb dybVar = szb.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            cxbVar.c = dybVar;
            return;
        }
        if (d == '/') {
            cxbVar.c = szb.f0;
            return;
        }
        nxb nxbVar = szb.a;
        if (d == '>') {
            cxbVar.k();
            cxbVar.c = nxbVar;
        } else if (d == 65535) {
            cxbVar.l(this);
            cxbVar.c = nxbVar;
        } else {
            cxbVar.m(this);
            il1Var.q();
            cxbVar.c = dybVar;
        }
    }
}
