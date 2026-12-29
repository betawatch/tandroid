// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum jte extends wue {
    public jte() {
        super("AfterAttributeName", 35);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        ite iteVar = wue.b0;
        if (d == 0) {
            gseVar.m(this);
            gseVar.i.u((char) 65533);
            gseVar.c = iteVar;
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
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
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
                        gseVar.i.A();
                        yl1Var.q();
                        gseVar.c = iteVar;
                        break;
                }
                return;
            }
            gseVar.m(this);
            gseVar.i.A();
            gseVar.i.u(d);
            gseVar.c = iteVar;
        }
    }
}
