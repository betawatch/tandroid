// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum kxb extends izb {
    public kxb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        if (!kk1Var.o()) {
            swbVar.h("</");
            swbVar.c = izb.L;
            return;
        }
        swbVar.d(false);
        nwb nwbVar = swbVar.i;
        char i = kk1Var.i();
        nwbVar.getClass();
        nwbVar.y(String.valueOf(i));
        swbVar.h.append(kk1Var.i());
        swbVar.a(izb.Q);
    }
}
