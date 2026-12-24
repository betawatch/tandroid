// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public enum mhc extends rhc {
    public mhc() {
        super("CdataSection", 66);
    }

    @Override // rhc
    public final void c(bfc bfcVar, on1 on1Var) {
        String c;
        StringBuilder sb = bfcVar.h;
        String[] strArr = on1Var.h;
        char[] cArr = on1Var.a;
        int p = on1Var.p("]]>");
        if (p != -1) {
            c = on1.c(cArr, strArr, on1Var.e, p);
            on1Var.e += p;
        } else {
            on1Var.b();
            int i = on1Var.e;
            c = on1.c(cArr, strArr, i, on1Var.c - i);
            on1Var.e = on1Var.c;
        }
        sb.append(c);
        if (on1Var.k("]]>") || on1Var.j()) {
            String sb2 = sb.toString();
            pec pecVar = new pec(5, (byte) 2);
            pecVar.e = sb2;
            bfcVar.g(pecVar);
            bfcVar.c = rhc.a;
        }
    }
}
