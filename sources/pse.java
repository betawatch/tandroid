// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum pse extends wue {
    public pse() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.o()) {
            gseVar.d(false);
            gseVar.c = wue.L;
        } else {
            gseVar.h("</");
            gseVar.c = wue.f;
        }
    }
}
