// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum axb extends izb {
    public axb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        if (d == '!') {
            swbVar.h("<!");
            swbVar.c = izb.J;
        } else if (d == '/') {
            swbVar.e();
            swbVar.c = izb.H;
        } else {
            swbVar.h("<");
            kk1Var.q();
            swbVar.c = izb.f;
        }
    }
}
