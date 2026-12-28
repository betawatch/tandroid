// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum tqe extends vre {
    public tqe() {
        super("CommentStartDash", 45);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        voe voeVar = fpeVar.n;
        char d = xl1Var.d();
        uqe uqeVar = vre.n0;
        if (d == 0) {
            fpeVar.m(this);
            voeVar.e.append((char) 65533);
            fpeVar.c = uqeVar;
            return;
        }
        if (d == '-') {
            fpeVar.c = vre.m0;
            return;
        }
        qpe qpeVar = vre.a;
        if (d == '>') {
            fpeVar.m(this);
            fpeVar.i();
            fpeVar.c = qpeVar;
        } else if (d != 65535) {
            voeVar.e.append(d);
            fpeVar.c = uqeVar;
        } else {
            fpeVar.l(this);
            fpeVar.i();
            fpeVar.c = qpeVar;
        }
    }
}
