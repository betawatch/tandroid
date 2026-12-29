// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum kse extends wue {
    public kse() {
        super("RCDATAEndTagName", 12);
    }

    public static void e(gse gseVar, yl1 yl1Var) {
        gseVar.h("</".concat(gseVar.h.toString()));
        yl1Var.q();
        gseVar.c = wue.c;
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.o()) {
            String e = yl1Var.e();
            gseVar.i.y(e);
            gseVar.h.append(e);
            return;
        }
        char d = yl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            if (gseVar.n()) {
                gseVar.c = wue.a0;
                return;
            } else {
                e(gseVar, yl1Var);
                return;
            }
        }
        if (d == '/') {
            if (gseVar.n()) {
                gseVar.c = wue.i0;
                return;
            } else {
                e(gseVar, yl1Var);
                return;
            }
        }
        if (d != '>') {
            e(gseVar, yl1Var);
        } else if (!gseVar.n()) {
            e(gseVar, yl1Var);
        } else {
            gseVar.k();
            gseVar.c = wue.a;
        }
    }
}
