// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum syb extends szb {
    public syb() {
        super("CommentEndDash", 47);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        swb swbVar = cxbVar.n;
        char d = il1Var.d();
        ryb rybVar = szb.k0;
        if (d == 0) {
            cxbVar.m(this);
            StringBuilder sb = swbVar.e;
            sb.append('-');
            sb.append((char) 65533);
            cxbVar.c = rybVar;
            return;
        }
        if (d == '-') {
            cxbVar.c = szb.m0;
            return;
        }
        if (d == 65535) {
            cxbVar.l(this);
            cxbVar.i();
            cxbVar.c = szb.a;
        } else {
            StringBuilder sb2 = swbVar.e;
            sb2.append('-');
            sb2.append(d);
            cxbVar.c = rybVar;
        }
    }
}
