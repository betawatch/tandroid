// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public enum rue extends wue {
    public rue() {
        super("CdataSection", 66);
    }

    @Override // wue
    public final void c(gse gseVar, yl1 yl1Var) {
        String c;
        StringBuilder sb = gseVar.h;
        String[] strArr = yl1Var.h;
        char[] cArr = yl1Var.a;
        int p = yl1Var.p("]]>");
        if (p != -1) {
            c = yl1.c(cArr, strArr, yl1Var.e, p);
            yl1Var.e += p;
        } else {
            yl1Var.b();
            int i = yl1Var.e;
            c = yl1.c(cArr, strArr, i, yl1Var.c - i);
            yl1Var.e = yl1Var.c;
        }
        sb.append(c);
        if (yl1Var.k("]]>") || yl1Var.j()) {
            String sb2 = sb.toString();
            ure ureVar = new ure(5, (byte) 2);
            ureVar.e = sb2;
            gseVar.g(ureVar);
            gseVar.c = wue.a;
        }
    }
}
