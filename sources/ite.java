// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum ite extends wue {
    public ite() {
        super("AttributeName", 34);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        String h = yl1Var.h(wue.K0);
        bse bseVar = gseVar.i;
        String str = bseVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        bseVar.g = h;
        char d = yl1Var.d();
        if (d == 0) {
            gseVar.m(this);
            gseVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    gseVar.c = wue.i0;
                    return;
                }
                rse rseVar = wue.a;
                if (d == 65535) {
                    gseVar.l(this);
                    gseVar.c = rseVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case ex7.w0 /* 60 */:
                            break;
                        case ex7.x0 /* 61 */:
                            gseVar.c = wue.d0;
                            break;
                        case ex7.y0 /* 62 */:
                            gseVar.k();
                            gseVar.c = rseVar;
                            break;
                        default:
                            gseVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            gseVar.m(this);
            gseVar.i.u(d);
            return;
        }
        gseVar.c = wue.c0;
    }
}
