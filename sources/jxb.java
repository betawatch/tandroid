// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum jxb extends izb {
    public jxb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            swbVar.e();
            swbVar.h.append(kk1Var.i());
            swbVar.h("<" + kk1Var.i());
            swbVar.a(izb.R);
            return;
        }
        if (kk1Var.m('/')) {
            swbVar.e();
            swbVar.a(izb.P);
        } else {
            swbVar.f('<');
            swbVar.c = izb.L;
        }
    }
}
