// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum ote extends wue {
    public ote() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        String h = yl1Var.h(wue.L0);
        if (h.length() > 0) {
            gseVar.i.w(h);
        }
        char d = yl1Var.d();
        if (d == 0) {
            gseVar.m(this);
            gseVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                rse rseVar = wue.a;
                if (d == 65535) {
                    gseVar.l(this);
                    gseVar.c = rseVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = gseVar.c('>', true);
                        bse bseVar = gseVar.i;
                        if (c != null) {
                            bseVar.x(c);
                            return;
                        } else {
                            bseVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case ex7.w0 /* 60 */:
                            case ex7.x0 /* 61 */:
                                break;
                            case ex7.y0 /* 62 */:
                                gseVar.k();
                                gseVar.c = rseVar;
                                break;
                            default:
                                gseVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            gseVar.m(this);
            gseVar.i.v(d);
            return;
        }
        gseVar.c = wue.a0;
    }
}
