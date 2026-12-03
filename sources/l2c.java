// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public enum l2c extends q2c {
    public l2c() {
        super("CdataSection", 66);
    }

    @Override // q2c
    public final void c(a0c a0cVar, kl1 kl1Var) {
        String c;
        StringBuilder sb = a0cVar.h;
        String[] strArr = kl1Var.h;
        char[] cArr = kl1Var.a;
        int p = kl1Var.p("]]>");
        if (p != -1) {
            c = kl1.c(cArr, strArr, kl1Var.e, p);
            kl1Var.e += p;
        } else {
            kl1Var.b();
            int i = kl1Var.e;
            c = kl1.c(cArr, strArr, i, kl1Var.c - i);
            kl1Var.e = kl1Var.c;
        }
        sb.append(c);
        if (kl1Var.k("]]>") || kl1Var.j()) {
            String sb2 = sb.toString();
            nzb nzbVar = new nzb(5, (byte) 2);
            nzbVar.e = sb2;
            a0cVar.g(nzbVar);
            a0cVar.c = q2c.a;
        }
    }
}
