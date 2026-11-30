// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum qxb extends izb {
    public qxb() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        nxb nxbVar = izb.S;
        if (d == 0) {
            swbVar.m(this);
            swbVar.f((char) 65533);
            swbVar.c = nxbVar;
            return;
        }
        if (d == '-') {
            swbVar.f(d);
            return;
        }
        if (d == '<') {
            swbVar.f(d);
            swbVar.c = izb.V;
        } else if (d == '>') {
            swbVar.f(d);
            swbVar.c = izb.f;
        } else if (d != 65535) {
            swbVar.f(d);
            swbVar.c = nxbVar;
        } else {
            swbVar.l(this);
            swbVar.c = izb.a;
        }
    }
}
