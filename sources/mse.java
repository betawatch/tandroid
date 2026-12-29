// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum mse extends wue {
    public mse() {
        super("RawtextEndTagOpen", 14);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.o()) {
            gseVar.d(false);
            gseVar.c = wue.I;
        } else {
            gseVar.h("</");
            gseVar.c = wue.e;
        }
    }
}
