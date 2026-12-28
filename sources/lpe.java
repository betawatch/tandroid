// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum lpe extends vre {
    public lpe() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.o()) {
            fpeVar.d(false);
            fpeVar.c = vre.I;
        } else {
            fpeVar.h("</");
            fpeVar.c = vre.e;
        }
    }
}
