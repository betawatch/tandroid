// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum qyb extends szb {
    public qyb() {
        super("CommentStartDash", 45);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        swb swbVar = cxbVar.n;
        char d = il1Var.d();
        ryb rybVar = szb.k0;
        if (d == 0) {
            cxbVar.m(this);
            swbVar.e.append((char) 65533);
            cxbVar.c = rybVar;
            return;
        }
        if (d == '-') {
            cxbVar.c = szb.j0;
            return;
        }
        nxb nxbVar = szb.a;
        if (d == '>') {
            cxbVar.m(this);
            cxbVar.i();
            cxbVar.c = nxbVar;
        } else if (d != 65535) {
            swbVar.e.append(d);
            cxbVar.c = rybVar;
        } else {
            cxbVar.l(this);
            cxbVar.i();
            cxbVar.c = nxbVar;
        }
    }
}
