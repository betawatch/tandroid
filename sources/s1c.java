// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public enum s1c extends x1c {
    public s1c() {
        super("CdataSection", 66);
    }

    @Override // x1c
    public final void c(hzb hzbVar, wk1 wk1Var) {
        String c;
        StringBuilder sb = hzbVar.h;
        String[] strArr = wk1Var.h;
        char[] cArr = wk1Var.a;
        int p = wk1Var.p("]]>");
        if (p != -1) {
            c = wk1.c(cArr, strArr, wk1Var.e, p);
            wk1Var.e += p;
        } else {
            wk1Var.b();
            int i = wk1Var.e;
            c = wk1.c(cArr, strArr, i, wk1Var.c - i);
            wk1Var.e = wk1Var.c;
        }
        sb.append(c);
        if (wk1Var.k("]]>") || wk1Var.j()) {
            String sb2 = sb.toString();
            vyb vybVar = new vyb(5, (byte) 2);
            vybVar.e = sb2;
            hzbVar.g(vybVar);
            hzbVar.c = x1c.a;
        }
    }
}
