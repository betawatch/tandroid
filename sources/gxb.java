// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public enum gxb extends szb {
    public gxb() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(cxb cxbVar, il1 il1Var) {
        cxbVar.h("</".concat(cxbVar.h.toString()));
        il1Var.q();
        cxbVar.c = szb.c;
    }

    @Override // szb
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.o()) {
            String e = il1Var.e();
            cxbVar.i.y(e);
            cxbVar.h.append(e);
            return;
        }
        char d = il1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (cxbVar.n()) {
                cxbVar.c = szb.X;
                return;
            } else {
                e(cxbVar, il1Var);
                return;
            }
        }
        if (d == '/') {
            if (cxbVar.n()) {
                cxbVar.c = szb.f0;
                return;
            } else {
                e(cxbVar, il1Var);
                return;
            }
        }
        if (d != '>') {
            e(cxbVar, il1Var);
        } else if (!cxbVar.n()) {
            e(cxbVar, il1Var);
        } else {
            cxbVar.k();
            cxbVar.c = szb.a;
        }
    }
}
