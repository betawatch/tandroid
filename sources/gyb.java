// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum gyb extends szb {
    public gyb() {
        super("BeforeAttributeValue", 36);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        kyb kybVar = szb.d0;
        if (d == 0) {
            cxbVar.m(this);
            cxbVar.i.v((char) 65533);
            cxbVar.c = kybVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                cxbVar.c = szb.b0;
                return;
            }
            if (d != '`') {
                nxb nxbVar = szb.a;
                if (d == 65535) {
                    cxbVar.l(this);
                    cxbVar.k();
                    cxbVar.c = nxbVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    il1Var.q();
                    cxbVar.c = kybVar;
                    return;
                }
                if (d == '\'') {
                    cxbVar.c = szb.c0;
                    return;
                }
                switch (d) {
                    case op7.w0 /* 60 */:
                    case op7.x0 /* 61 */:
                        break;
                    case op7.y0 /* 62 */:
                        cxbVar.m(this);
                        cxbVar.k();
                        cxbVar.c = nxbVar;
                        break;
                    default:
                        il1Var.q();
                        cxbVar.c = kybVar;
                        break;
                }
                return;
            }
            cxbVar.m(this);
            cxbVar.i.v(d);
            cxbVar.c = kybVar;
        }
    }
}
