// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum hzb extends szb {
    public hzb() {
        super("AfterDoctypeSystemKeyword", 60);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            cxbVar.c = szb.z0;
            return;
        }
        if (d == '\"') {
            cxbVar.m(this);
            cxbVar.c = szb.A0;
            return;
        }
        if (d == '\'') {
            cxbVar.m(this);
            cxbVar.c = szb.B0;
            return;
        }
        nxb nxbVar = szb.a;
        if (d == '>') {
            cxbVar.m(this);
            cxbVar.j();
            cxbVar.c = nxbVar;
        } else if (d != 65535) {
            cxbVar.m(this);
            cxbVar.j();
        } else {
            cxbVar.l(this);
            cxbVar.j();
            cxbVar.c = nxbVar;
        }
    }
}
