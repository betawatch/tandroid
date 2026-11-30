// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum nxb extends izb {
    public nxb() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i == 0) {
            swbVar.m(this);
            kk1Var.a();
            swbVar.f((char) 65533);
        } else if (i == '-') {
            swbVar.f(i);
            swbVar.a(izb.T);
        } else if (i == '<') {
            swbVar.f(i);
            swbVar.a(izb.V);
        } else if (i != 65535) {
            swbVar.h(kk1Var.g('-', '<', 0));
        } else {
            swbVar.l(this);
            swbVar.c = izb.a;
        }
    }
}
