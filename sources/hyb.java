// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum hyb extends izb {
    public hyb() {
        super("Comment", 46);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        iwb iwbVar = swbVar.n;
        char i = kk1Var.i();
        if (i == 0) {
            swbVar.m(this);
            kk1Var.a();
            iwbVar.e.append((char) 65533);
        } else if (i == '-') {
            swbVar.a(izb.l0);
        } else {
            if (i != 65535) {
                iwbVar.e.append(kk1Var.g('-', 0));
                return;
            }
            swbVar.l(this);
            swbVar.i();
            swbVar.c = izb.a;
        }
    }
}
