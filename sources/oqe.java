// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum oqe extends vre {
    public oqe() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        gqe gqeVar = vre.a0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            fpeVar.c = gqeVar;
            return;
        }
        if (d == '/') {
            fpeVar.c = vre.i0;
            return;
        }
        qpe qpeVar = vre.a;
        if (d == '>') {
            fpeVar.k();
            fpeVar.c = qpeVar;
        } else if (d == 65535) {
            fpeVar.l(this);
            fpeVar.c = qpeVar;
        } else {
            fpeVar.m(this);
            xl1Var.q();
            fpeVar.c = gqeVar;
        }
    }
}
