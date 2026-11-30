// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum myb extends izb {
    public myb() {
        super("Doctype", 50);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        nyb nybVar = izb.p0;
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            swbVar.c = nybVar;
            return;
        }
        if (d != '>') {
            if (d != 65535) {
                swbVar.m(this);
                swbVar.c = nybVar;
                return;
            }
            swbVar.l(this);
        }
        swbVar.m(this);
        swbVar.m.s();
        swbVar.j();
        swbVar.c = izb.a;
    }
}
