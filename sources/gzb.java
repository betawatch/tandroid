// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum gzb extends izb {
    public gzb() {
        super("TagOpen", 7);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i == '!') {
            swbVar.a(izb.h0);
            return;
        }
        if (i == '/') {
            swbVar.a(izb.n);
            return;
        }
        if (i == '?') {
            swbVar.a(izb.g0);
            return;
        }
        if (kk1Var.o()) {
            swbVar.d(true);
            swbVar.c = izb.r;
        } else {
            swbVar.m(this);
            swbVar.f('<');
            swbVar.c = izb.a;
        }
    }
}
