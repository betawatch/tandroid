// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum czb extends izb {
    public czb() {
        super("BogusDoctype", 65);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        dxb dxbVar = izb.a;
        if (d == '>') {
            swbVar.j();
            swbVar.c = dxbVar;
        } else {
            if (d != 65535) {
                return;
            }
            swbVar.j();
            swbVar.c = dxbVar;
        }
    }
}
