// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum jqe extends vre {
    public jqe() {
        super("BeforeAttributeValue", 36);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        nqe nqeVar = vre.g0;
        if (d == 0) {
            fpeVar.m(this);
            fpeVar.i.v((char) 65533);
            fpeVar.c = nqeVar;
            return;
        }
        if (d != ' ') {
            if (d == '\"') {
                fpeVar.c = vre.e0;
                return;
            }
            if (d != '`') {
                qpe qpeVar = vre.a;
                if (d == 65535) {
                    fpeVar.l(this);
                    fpeVar.k();
                    fpeVar.c = qpeVar;
                    return;
                }
                if (d == '\t' || d == '\n' || d == '\f' || d == '\r') {
                    return;
                }
                if (d == '&') {
                    xl1Var.q();
                    fpeVar.c = nqeVar;
                    return;
                }
                if (d == '\'') {
                    fpeVar.c = vre.f0;
                    return;
                }
                switch (d) {
                    case yv7.w0 /* 60 */:
                    case yv7.x0 /* 61 */:
                        break;
                    case yv7.y0 /* 62 */:
                        fpeVar.m(this);
                        fpeVar.k();
                        fpeVar.c = qpeVar;
                        break;
                    default:
                        xl1Var.q();
                        fpeVar.c = nqeVar;
                        break;
                }
                return;
            }
            fpeVar.m(this);
            fpeVar.i.v(d);
            fpeVar.c = nqeVar;
        }
    }
}
