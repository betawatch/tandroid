// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum ixb extends izb {
    public ixb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.j()) {
            swbVar.l(this);
            swbVar.c = izb.a;
            return;
        }
        char d = kk1Var.d();
        gxb gxbVar = izb.L;
        if (d == 0) {
            swbVar.m(this);
            swbVar.f((char) 65533);
            swbVar.c = gxbVar;
        } else {
            if (d == '-') {
                swbVar.f(d);
                return;
            }
            if (d == '<') {
                swbVar.c = izb.O;
            } else if (d != '>') {
                swbVar.f(d);
                swbVar.c = gxbVar;
            } else {
                swbVar.f(d);
                swbVar.c = izb.f;
            }
        }
    }
}
