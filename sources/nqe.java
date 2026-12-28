// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum nqe extends vre {
    public nqe() {
        super("AttributeValue_unquoted", 39);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String h = xl1Var.h(vre.L0);
        if (h.length() > 0) {
            fpeVar.i.w(h);
        }
        char d = xl1Var.d();
        if (d == 0) {
            fpeVar.m(this);
            fpeVar.i.v((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '`') {
                qpe qpeVar = vre.a;
                if (d == 65535) {
                    fpeVar.l(this);
                    fpeVar.c = qpeVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    if (d == '&') {
                        int[] c = fpeVar.c('>', true);
                        ape apeVar = fpeVar.i;
                        if (c != null) {
                            apeVar.x(c);
                            return;
                        } else {
                            apeVar.v('&');
                            return;
                        }
                    }
                    if (d != '\'') {
                        switch (d) {
                            case yv7.w0 /* 60 */:
                            case yv7.x0 /* 61 */:
                                break;
                            case yv7.y0 /* 62 */:
                                fpeVar.k();
                                fpeVar.c = qpeVar;
                                break;
                            default:
                                fpeVar.i.v(d);
                                break;
                        }
                        return;
                    }
                }
            }
            fpeVar.m(this);
            fpeVar.i.v(d);
            return;
        }
        fpeVar.c = vre.a0;
    }
}
