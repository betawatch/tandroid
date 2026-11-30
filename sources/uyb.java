// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum uyb extends izb {
    public uyb() {
        super("AfterDoctypePublicIdentifier", 58);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            swbVar.c = izb.x0;
            return;
        }
        if (d == '\"') {
            swbVar.m(this);
            swbVar.c = izb.A0;
            return;
        }
        if (d == '\'') {
            swbVar.m(this);
            swbVar.c = izb.B0;
            return;
        }
        dxb dxbVar = izb.a;
        if (d == '>') {
            swbVar.j();
            swbVar.c = dxbVar;
        } else if (d != 65535) {
            swbVar.m(this);
            swbVar.c = izb.D0;
        } else {
            swbVar.l(this);
            swbVar.j();
            swbVar.c = dxbVar;
        }
    }
}
