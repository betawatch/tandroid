// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum ope extends vre {
    public ope() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.o()) {
            fpeVar.d(false);
            fpeVar.c = vre.L;
        } else {
            fpeVar.h("</");
            fpeVar.c = vre.f;
        }
    }
}
