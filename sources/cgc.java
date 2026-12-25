// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public enum cgc extends hgc {
    public cgc() {
        super("CdataSection", 66);
    }

    @Override // hgc
    public final void c(rdc rdcVar, mn1 mn1Var) {
        String c;
        StringBuilder sb = rdcVar.h;
        String[] strArr = mn1Var.h;
        char[] cArr = mn1Var.a;
        int p = mn1Var.p("]]>");
        if (p != -1) {
            c = mn1.c(cArr, strArr, mn1Var.e, p);
            mn1Var.e += p;
        } else {
            mn1Var.b();
            int i = mn1Var.e;
            c = mn1.c(cArr, strArr, i, mn1Var.c - i);
            mn1Var.e = mn1Var.c;
        }
        sb.append(c);
        if (mn1Var.k("]]>") || mn1Var.j()) {
            String sb2 = sb.toString();
            fdc fdcVar = new fdc(5, (byte) 2);
            fdcVar.e = sb2;
            rdcVar.g(fdcVar);
            rdcVar.c = hgc.a;
        }
    }
}
