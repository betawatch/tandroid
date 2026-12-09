// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public enum b5c extends g5c {
    public b5c() {
        super("CdataSection", 66);
    }

    @Override // g5c
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String c;
        StringBuilder sb = q2cVar.h;
        String[] strArr = ul1Var.h;
        char[] cArr = ul1Var.a;
        int p = ul1Var.p("]]>");
        if (p != -1) {
            c = ul1.c(cArr, strArr, ul1Var.e, p);
            ul1Var.e += p;
        } else {
            ul1Var.b();
            int i = ul1Var.e;
            c = ul1.c(cArr, strArr, i, ul1Var.c - i);
            ul1Var.e = ul1Var.c;
        }
        sb.append(c);
        if (ul1Var.k("]]>") || ul1Var.j()) {
            String sb2 = sb.toString();
            e2c e2cVar = new e2c(5, (byte) 2);
            e2cVar.e = sb2;
            q2cVar.g(e2cVar);
            q2cVar.c = g5c.a;
        }
    }
}
