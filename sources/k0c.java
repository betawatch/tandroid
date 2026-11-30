// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public enum k0c extends p0c {
    public k0c() {
        super("CdataSection", 66);
    }

    @Override // p0c
    public final void c(zxb zxbVar, kk1 kk1Var) {
        String c;
        StringBuilder sb = zxbVar.h;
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
            nxb nxbVar = new nxb(5, (byte) 2);
            nxbVar.e = sb2;
            zxbVar.g(nxbVar);
            zxbVar.c = p0c.a;
        }
    }
}
