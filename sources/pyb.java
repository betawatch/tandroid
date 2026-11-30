// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum pyb extends izb {
    public pyb() {
        super("AfterDoctypeName", 53);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        boolean j = kk1Var.j();
        dxb dxbVar = izb.a;
        if (j) {
            swbVar.l(this);
            swbVar.j();
            swbVar.c = dxbVar;
            return;
        }
        if (kk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            kk1Var.a();
            return;
        }
        if (kk1Var.m('>')) {
            swbVar.j();
            swbVar.a(dxbVar);
        } else if (kk1Var.l("PUBLIC")) {
            swbVar.c = izb.s0;
        } else if (kk1Var.l("SYSTEM")) {
            swbVar.c = izb.y0;
        } else {
            swbVar.m(this);
            swbVar.a(izb.D0);
        }
    }
}
