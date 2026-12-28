// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum dre extends vre {
    public dre() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            fpeVar.c = vre.w0;
            return;
        }
        if (d == '\"') {
            fpeVar.m(this);
            fpeVar.c = vre.x0;
            return;
        }
        if (d == '\'') {
            fpeVar.m(this);
            fpeVar.c = vre.y0;
            return;
        }
        qpe qpeVar = vre.a;
        if (d == '>') {
            fpeVar.m(this);
            fpeVar.j();
            fpeVar.c = qpeVar;
        } else if (d != 65535) {
            fpeVar.m(this);
            fpeVar.c = vre.G0;
        } else {
            fpeVar.l(this);
            fpeVar.j();
            fpeVar.c = qpeVar;
        }
    }
}
