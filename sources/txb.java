// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum txb extends izb {
    public txb() {
        super("BeforeAttributeName", 33);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        uxb uxbVar = izb.Y;
        if (d == 0) {
            swbVar.m(this);
            swbVar.i.A();
            kk1Var.q();
            swbVar.c = uxbVar;
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    swbVar.c = izb.f0;
                    return;
                }
                dxb dxbVar = izb.a;
                if (d == 65535) {
                    swbVar.l(this);
                    swbVar.c = dxbVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                switch (d) {
                    case ep7.w0 /* 60 */:
                    case ep7.x0 /* 61 */:
                        break;
                    case ep7.y0 /* 62 */:
                        swbVar.k();
                        swbVar.c = dxbVar;
                        break;
                    default:
                        swbVar.i.A();
                        kk1Var.q();
                        swbVar.c = uxbVar;
                        break;
                }
                return;
            }
            swbVar.m(this);
            swbVar.i.A();
            swbVar.i.u(d);
            swbVar.c = uxbVar;
        }
    }
}
