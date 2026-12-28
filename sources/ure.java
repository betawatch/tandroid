// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum ure extends vre {
    public ure() {
        super("EndTagOpen", 8);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        boolean j = xl1Var.j();
        qpe qpeVar = vre.a;
        if (j) {
            fpeVar.l(this);
            fpeVar.h("</");
            fpeVar.c = qpeVar;
        } else if (xl1Var.o()) {
            fpeVar.d(false);
            fpeVar.c = vre.r;
        } else if (xl1Var.m('>')) {
            fpeVar.m(this);
            fpeVar.a(qpeVar);
        } else {
            fpeVar.m(this);
            fpeVar.a(vre.j0);
        }
    }
}
