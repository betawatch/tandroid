// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum jpe extends vre {
    public jpe() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(fpe fpeVar, xl1 xl1Var) {
        fpeVar.h("</".concat(fpeVar.h.toString()));
        xl1Var.q();
        fpeVar.c = vre.c;
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.o()) {
            String e = xl1Var.e();
            fpeVar.i.y(e);
            fpeVar.h.append(e);
            return;
        }
        char d = xl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (fpeVar.n()) {
                fpeVar.c = vre.a0;
                return;
            } else {
                e(fpeVar, xl1Var);
                return;
            }
        }
        if (d == '/') {
            if (fpeVar.n()) {
                fpeVar.c = vre.i0;
                return;
            } else {
                e(fpeVar, xl1Var);
                return;
            }
        }
        if (d != '>') {
            e(fpeVar, xl1Var);
        } else if (!fpeVar.n()) {
            e(fpeVar, xl1Var);
        } else {
            fpeVar.k();
            fpeVar.c = vre.a;
        }
    }
}
