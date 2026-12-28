// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum hqe extends vre {
    public hqe() {
        super("AttributeName", 34);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String h = xl1Var.h(vre.K0);
        ape apeVar = fpeVar.i;
        String str = apeVar.g;
        if (str != null) {
            h = str.concat(h);
        }
        apeVar.g = h;
        char d = xl1Var.d();
        if (d == 0) {
            fpeVar.m(this);
            fpeVar.i.u((char) 65533);
            return;
        }
        if (d != ' ') {
            if (d != '\"' && d != '\'') {
                if (d == '/') {
                    fpeVar.c = vre.i0;
                    return;
                }
                qpe qpeVar = vre.a;
                if (d == 65535) {
                    fpeVar.l(this);
                    fpeVar.c = qpeVar;
                    return;
                }
                if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                    switch (d) {
                        case yv7.w0 /* 60 */:
                            break;
                        case yv7.x0 /* 61 */:
                            fpeVar.c = vre.d0;
                            break;
                        case yv7.y0 /* 62 */:
                            fpeVar.k();
                            fpeVar.c = qpeVar;
                            break;
                        default:
                            fpeVar.i.u(d);
                            break;
                    }
                    return;
                }
            }
            fpeVar.m(this);
            fpeVar.i.u(d);
            return;
        }
        fpeVar.c = vre.c0;
    }
}
