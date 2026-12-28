// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum rqe extends vre {
    public rqe() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.k("--")) {
            fpeVar.n.s();
            fpeVar.c = vre.l0;
        } else if (xl1Var.l("DOCTYPE")) {
            fpeVar.c = vre.r0;
        } else if (xl1Var.k("[CDATA[")) {
            fpeVar.e();
            fpeVar.c = vre.H0;
        } else {
            fpeVar.m(this);
            fpeVar.a(vre.j0);
        }
    }
}
