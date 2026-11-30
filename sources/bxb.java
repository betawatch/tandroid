// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum bxb extends izb {
    public bxb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            swbVar.d(false);
            swbVar.c = izb.I;
        } else {
            swbVar.h("</");
            swbVar.c = izb.f;
        }
    }
}
