// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public enum gfc extends lfc {
    public gfc() {
        super("CdataSection", 66);
    }

    @Override // lfc
    public final void c(vcc vccVar, qm1 qm1Var) {
        String c;
        StringBuilder sb = vccVar.h;
        String[] strArr = qm1Var.h;
        char[] cArr = qm1Var.a;
        int p = qm1Var.p("]]>");
        if (p != -1) {
            c = qm1.c(cArr, strArr, qm1Var.e, p);
            qm1Var.e += p;
        } else {
            qm1Var.b();
            int i = qm1Var.e;
            c = qm1.c(cArr, strArr, i, qm1Var.c - i);
            qm1Var.e = qm1Var.c;
        }
        sb.append(c);
        if (qm1Var.k("]]>") || qm1Var.j()) {
            String sb2 = sb.toString();
            jcc jccVar = new jcc(5, (byte) 2);
            jccVar.e = sb2;
            vccVar.g(jccVar);
            vccVar.c = lfc.a;
        }
    }
}
