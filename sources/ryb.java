// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum ryb extends szb {
    public ryb() {
        super("Comment", 46);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        swb swbVar = cxbVar.n;
        char i = il1Var.i();
        if (i == 0) {
            cxbVar.m(this);
            il1Var.a();
            swbVar.e.append((char) 65533);
        } else if (i == '-') {
            cxbVar.a(szb.l0);
        } else {
            if (i != 65535) {
                swbVar.e.append(il1Var.g('-', 0));
                return;
            }
            cxbVar.l(this);
            cxbVar.i();
            cxbVar.c = szb.a;
        }
    }
}
