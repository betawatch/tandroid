// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum iqe extends vre {
    public iqe() {
        super("AfterAttributeName", 35);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        hqe hqeVar = vre.b0;
        if (d == 0) {
            fpeVar.m(this);
            fpeVar.i.u((char) 65533);
            fpeVar.c = hqeVar;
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
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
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
                        fpeVar.i.A();
                        xl1Var.q();
                        fpeVar.c = hqeVar;
                        break;
                }
                return;
            }
            fpeVar.m(this);
            fpeVar.i.A();
            fpeVar.i.u(d);
            fpeVar.c = hqeVar;
        }
    }
}
