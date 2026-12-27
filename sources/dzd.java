// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public enum dzd extends izd {
    public dzd() {
        super("CdataSection", 66);
    }

    @Override // izd
    public final void c(swd swdVar, hn1 hn1Var) {
        String c;
        StringBuilder sb = swdVar.h;
        String[] strArr = hn1Var.h;
        char[] cArr = hn1Var.a;
        int p = hn1Var.p("]]>");
        if (p != -1) {
            c = hn1.c(cArr, strArr, hn1Var.e, p);
            hn1Var.e += p;
        } else {
            hn1Var.b();
            int i = hn1Var.e;
            c = hn1.c(cArr, strArr, i, hn1Var.c - i);
            hn1Var.e = hn1Var.c;
        }
        sb.append(c);
        if (hn1Var.k("]]>") || hn1Var.j()) {
            String sb2 = sb.toString();
            gwd gwdVar = new gwd(5, (byte) 2);
            gwdVar.e = sb2;
            swdVar.g(gwdVar);
            swdVar.c = izd.a;
        }
    }
}
