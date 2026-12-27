// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public enum p0e extends u0e {
    public p0e() {
        super("CdataSection", 66);
    }

    @Override // u0e
    public final void c(eyd eydVar, in1 in1Var) {
        String c;
        StringBuilder sb = eydVar.h;
        String[] strArr = in1Var.h;
        char[] cArr = in1Var.a;
        int p = in1Var.p("]]>");
        if (p != -1) {
            c = in1.c(cArr, strArr, in1Var.e, p);
            in1Var.e += p;
        } else {
            in1Var.b();
            int i = in1Var.e;
            c = in1.c(cArr, strArr, i, in1Var.c - i);
            in1Var.e = in1Var.c;
        }
        sb.append(c);
        if (in1Var.k("]]>") || in1Var.j()) {
            String sb2 = sb.toString();
            sxd sxdVar = new sxd(5, (byte) 2);
            sxdVar.e = sb2;
            eydVar.g(sxdVar);
            eydVar.c = u0e.a;
        }
    }
}
