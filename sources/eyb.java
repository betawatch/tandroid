// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum eyb extends szb {
    public eyb() {
        super("AttributeName", 34);
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        String h = il1Var.h(szb.H0);
        xwb xwbVar = cxbVar.i;
        String str = xwbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        xwbVar.g = h;
        char d = il1Var.d();
        if (d == 0) {
            cxbVar.m(this);
            cxbVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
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
                            cxbVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            cxbVar.m(this);
            cxbVar.i.u(d);
            return;
        }
        cxbVar.c = szb.Z;
    }
}
