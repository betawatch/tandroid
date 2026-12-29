// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum kte extends wue {
    public kte() {
        super("BeforeAttributeValue", 36);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        char d = yl1Var.d();
        ote oteVar = wue.g0;
        if (d == 0) {
            gseVar.m(this);
            gseVar.i.v((char) 65533);
            gseVar.c = oteVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                gseVar.c = wue.e0;
                return;
            }
            if (d != '`') {
                rse rseVar = wue.a;
                if (d == 65535) {
                    gseVar.l(this);
                    gseVar.k();
                    gseVar.c = rseVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    yl1Var.q();
                    gseVar.c = oteVar;
                    return;
                }
                if (d == '\'') {
                    gseVar.c = wue.f0;
                    return;
                }
                switch (d) {
                    case ex7.w0 /* 60 */:
                    case ex7.x0 /* 61 */:
                        break;
                    case ex7.y0 /* 62 */:
                        gseVar.m(this);
                        gseVar.k();
                        gseVar.c = rseVar;
                        break;
                    default:
                        yl1Var.q();
                        gseVar.c = oteVar;
                        break;
                }
                return;
            }
            gseVar.m(this);
            gseVar.i.v(d);
            gseVar.c = oteVar;
        }
    }
}
