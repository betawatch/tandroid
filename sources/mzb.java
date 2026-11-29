// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum mzb extends szb {
    public mzb() {
        super("BogusDoctype", 65);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        nxb nxbVar = szb.a;
        if (d == '>') {
            cxbVar.j();
            cxbVar.c = nxbVar;
        } else {
            if (d != 65535) {
                return;
            }
            cxbVar.j();
            cxbVar.c = nxbVar;
        }
    }
}
