// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum pxb extends izb {
    public pxb() {
        super("ScriptDataDoubleEscapedDash", 29);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        nxb nxbVar = izb.S;
        if (d == 0) {
            swbVar.m(this);
            swbVar.f((char) 65533);
            swbVar.c = nxbVar;
        } else if (d == '-') {
            swbVar.f(d);
            swbVar.c = izb.U;
        } else if (d == '<') {
            swbVar.f(d);
            swbVar.c = izb.V;
        } else if (d != 65535) {
            swbVar.f(d);
            swbVar.c = nxbVar;
        } else {
            swbVar.l(this);
            swbVar.c = izb.a;
        }
    }
}
