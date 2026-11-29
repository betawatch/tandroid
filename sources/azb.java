// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum azb extends szb {
    public azb() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            cxbVar.c = szb.t0;
            return;
        }
        if (d == '\"') {
            cxbVar.m(this);
            cxbVar.c = szb.u0;
            return;
        }
        if (d == '\'') {
            cxbVar.m(this);
            cxbVar.c = szb.v0;
            return;
        }
        nxb nxbVar = szb.a;
        if (d == '>') {
            cxbVar.m(this);
            cxbVar.j();
            cxbVar.c = nxbVar;
        } else if (d != 65535) {
            cxbVar.m(this);
            cxbVar.c = szb.D0;
        } else {
            cxbVar.l(this);
            cxbVar.j();
            cxbVar.c = nxbVar;
        }
    }
}
