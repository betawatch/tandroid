// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum eyb extends izb {
    public eyb() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.k("--")) {
            swbVar.n.s();
            swbVar.c = izb.i0;
        } else if (kk1Var.l("DOCTYPE")) {
            swbVar.c = izb.o0;
        } else if (kk1Var.k("[CDATA[")) {
            swbVar.e();
            swbVar.c = izb.E0;
        } else {
            swbVar.m(this);
            swbVar.a(izb.g0);
        }
    }
}
