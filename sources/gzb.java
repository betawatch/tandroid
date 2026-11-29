// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum gzb extends szb {
    public gzb() {
        super("BetweenDoctypePublicAndSystemIdentifiers", 59);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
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
