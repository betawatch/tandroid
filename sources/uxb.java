// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum uxb extends izb {
    public uxb() {
        super("AttributeName", 34);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        String h = kk1Var.h(izb.H0);
        nwb nwbVar = swbVar.i;
        String str = nwbVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        nwbVar.g = h;
        char d = kk1Var.d();
        if (d == 0) {
            swbVar.m(this);
            swbVar.i.u((char) 65533);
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
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case ep7.w0 /* 60 */:
                            break;
                        case ep7.x0 /* 61 */:
                            swbVar.c = izb.a0;
                            break;
                        case ep7.y0 /* 62 */:
                            swbVar.k();
                            swbVar.c = dxbVar;
                            break;
                        default:
                            swbVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            swbVar.m(this);
            swbVar.i.u(d);
            return;
        }
        swbVar.c = izb.Z;
    }
}
