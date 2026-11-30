// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum lyb extends izb {
    public lyb() {
        super("CommentEndBang", 49);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        iwb iwbVar = swbVar.n;
        char d = kk1Var.d();
        hyb hybVar = izb.k0;
        if (d == 0) {
            swbVar.m(this);
            StringBuilder sb = iwbVar.e;
            sb.append("--!");
            sb.append((char) 65533);
            swbVar.c = hybVar;
            return;
        }
        if (d == '-') {
            iwbVar.e.append("--!");
            swbVar.c = izb.l0;
            return;
        }
        dxb dxbVar = izb.a;
        if (d == '>') {
            swbVar.i();
            swbVar.c = dxbVar;
        } else if (d == 65535) {
            swbVar.l(this);
            swbVar.i();
            swbVar.c = dxbVar;
        } else {
            StringBuilder sb2 = iwbVar.e;
            sb2.append("--!");
            sb2.append(d);
            swbVar.c = hybVar;
        }
    }
}
