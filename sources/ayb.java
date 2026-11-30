// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum ayb extends izb {
    public ayb() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        String h = kk1Var.h(izb.I0);
        if (h.length() > 0) {
            swbVar.i.w(h);
        }
        char d = kk1Var.d();
        if (d == 0) {
            swbVar.m(this);
            swbVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                dxb dxbVar = izb.a;
                if (d == 65535) {
                    swbVar.l(this);
                    swbVar.c = dxbVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = swbVar.c('>', true);
                        nwb nwbVar = swbVar.i;
                        if (c != null) {
                            nwbVar.x(c);
                            return;
                        } else {
                            nwbVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case ep7.w0 /* 60 */:
                            case ep7.x0 /* 61 */:
                                break;
                            case ep7.y0 /* 62 */:
                                swbVar.k();
                                swbVar.c = dxbVar;
                                break;
                            default:
                                swbVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            swbVar.m(this);
            swbVar.i.v(d);
            return;
        }
        swbVar.c = izb.X;
    }
}
