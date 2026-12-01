// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public enum q1c extends v1c {
    public q1c() {
        super("CdataSection", 66);
    }

    @Override // v1c
    public final void c(fzb fzbVar, wk1 wk1Var) {
        String c;
        StringBuilder sb = fzbVar.h;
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
            tyb tybVar = new tyb(5, (byte) 2);
            tybVar.e = sb2;
            fzbVar.g(tybVar);
            fzbVar.c = v1c.a;
        }
    }
}
