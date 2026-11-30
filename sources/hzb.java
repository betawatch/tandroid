// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum hzb extends izb {
    public hzb() {
        super("EndTagOpen", 8);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        boolean j = kk1Var.j();
        dxb dxbVar = izb.a;
        if (j) {
            swbVar.l(this);
            swbVar.h("</");
            swbVar.c = dxbVar;
        } else if (kk1Var.o()) {
            swbVar.d(false);
            swbVar.c = izb.r;
        } else if (kk1Var.m('>')) {
            swbVar.m(this);
            swbVar.a(dxbVar);
        } else {
            swbVar.m(this);
            swbVar.a(izb.g0);
        }
    }
}
