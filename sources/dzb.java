// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public enum dzb extends izb {
    public dzb() {
        super("CdataSection", 66);
    }

    @Override // izb
    public final void c(swb swbVar, kk1 kk1Var) {
        String c;
        StringBuilder sb = swbVar.h;
        String[] strArr = kk1Var.h;
        char[] cArr = kk1Var.a;
        int p = kk1Var.p("]]>");
        if (p != -1) {
            c = kk1.c(cArr, strArr, kk1Var.e, p);
            kk1Var.e += p;
        } else {
            kk1Var.b();
            int i = kk1Var.e;
            c = kk1.c(cArr, strArr, i, kk1Var.c - i);
            kk1Var.e = kk1Var.c;
        }
        sb.append(c);
        if (kk1Var.k("]]>") || kk1Var.j()) {
            String sb2 = sb.toString();
            gwb gwbVar = new gwb(5, (byte) 2);
            gwbVar.e = sb2;
            swbVar.g(gwbVar);
            swbVar.c = izb.a;
        }
    }
}
