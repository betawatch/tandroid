// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum lte extends wue {
    public lte() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        String g = yl1Var.g(wue.J0);
        int length = g.length();
        bse bseVar = gseVar.i;
        if (length > 0) {
            bseVar.w(g);
        } else {
            bseVar.j = true;
        }
        char d = yl1Var.d();
        if (d == 0) {
            gseVar.m(this);
            gseVar.i.v((char) 65533);
            return;
        }
        if (d == '\"') {
            gseVar.c = wue.h0;
            return;
        }
        if (d != '&') {
            if (d != 65535) {
                gseVar.i.v(d);
                return;
            } else {
                gseVar.l(this);
                gseVar.c = wue.a;
                return;
            }
        }
        int[] c = gseVar.c('\"', true);
        bse bseVar2 = gseVar.i;
        if (c != null) {
            bseVar2.x(c);
        } else {
            bseVar2.v('&');
        }
    }
}
