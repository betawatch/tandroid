// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public enum qre extends vre {
    public qre() {
        super("CdataSection", 66);
    }

    @Override // vre
    public final void c(fpe fpeVar, xl1 xl1Var) {
        String c;
        StringBuilder sb = fpeVar.h;
        String[] strArr = xl1Var.h;
        char[] cArr = xl1Var.a;
        int p = xl1Var.p("]]>");
        if (p != -1) {
            c = xl1.c(cArr, strArr, xl1Var.e, p);
            xl1Var.e += p;
        } else {
            xl1Var.b();
            int i = xl1Var.e;
            c = xl1.c(cArr, strArr, i, xl1Var.c - i);
            xl1Var.e = xl1Var.c;
        }
        sb.append(c);
        if (xl1Var.k("]]>") || xl1Var.j()) {
            String sb2 = sb.toString();
            toe toeVar = new toe(5, (byte) 2);
            toeVar.e = sb2;
            fpeVar.g(toeVar);
            fpeVar.c = vre.a;
        }
    }
}
