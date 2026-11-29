// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum fyb extends szb {
    public fyb() {
        super("AfterAttributeName", 35);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        eyb eybVar = szb.Y;
        if (d == 0) {
            cxbVar.m(this);
            cxbVar.i.u((char) 65533);
            cxbVar.c = eybVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    cxbVar.c = szb.f0;
                    return;
                }
                nxb nxbVar = szb.a;
                if (d == 65535) {
                    cxbVar.l(this);
                    cxbVar.c = nxbVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case op7.w0 /* 60 */:
                        break;
                    case op7.x0 /* 61 */:
                        cxbVar.c = szb.a0;
                        break;
                    case op7.y0 /* 62 */:
                        cxbVar.k();
                        cxbVar.c = nxbVar;
                        break;
                    default:
                        cxbVar.i.A();
                        il1Var.q();
                        cxbVar.c = eybVar;
                        break;
                }
                return;
            }
            cxbVar.m(this);
            cxbVar.i.A();
            cxbVar.i.u(d);
            cxbVar.c = eybVar;
        }
    }
}
