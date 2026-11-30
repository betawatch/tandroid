// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum gyb extends izb {
    public gyb() {
        super("CommentStartDash", 45);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        iwb iwbVar = swbVar.n;
        char d = kk1Var.d();
        hyb hybVar = izb.k0;
        if (d == 0) {
            swbVar.m(this);
            iwbVar.e.append((char) 65533);
            swbVar.c = hybVar;
            return;
        }
        if (d == '-') {
            swbVar.c = izb.j0;
            return;
        }
        dxb dxbVar = izb.a;
        if (d == '>') {
            swbVar.m(this);
            swbVar.i();
            swbVar.c = dxbVar;
        } else if (d != 65535) {
            iwbVar.e.append(d);
            swbVar.c = hybVar;
        } else {
            swbVar.l(this);
            swbVar.i();
            swbVar.c = dxbVar;
        }
    }
}
