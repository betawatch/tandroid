// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum byb extends izb {
    public byb() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        txb txbVar = izb.X;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            swbVar.c = txbVar;
            return;
        }
        if (d == '/') {
            swbVar.c = izb.f0;
            return;
        }
        dxb dxbVar = izb.a;
        if (d == '>') {
            swbVar.k();
            swbVar.c = dxbVar;
        } else if (d == 65535) {
            swbVar.l(this);
            swbVar.c = dxbVar;
        } else {
            swbVar.m(this);
            kk1Var.q();
            swbVar.c = txbVar;
        }
    }
}
