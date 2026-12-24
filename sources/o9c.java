// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public enum o9c extends t9c {
    public o9c() {
        super("CdataSection", 66);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        String c;
        StringBuilder sb = d7cVar.h;
        String[] strArr = rl1Var.h;
        char[] cArr = rl1Var.a;
        int p = rl1Var.p("]]>");
        if (p != -1) {
            c = rl1.c(cArr, strArr, rl1Var.e, p);
            rl1Var.e += p;
        } else {
            rl1Var.b();
            int i = rl1Var.e;
            c = rl1.c(cArr, strArr, i, rl1Var.c - i);
            rl1Var.e = rl1Var.c;
        }
        sb.append(c);
        if (rl1Var.k("]]>") || rl1Var.j()) {
            String sb2 = sb.toString();
            r6c r6cVar = new r6c(5, (byte) 2);
            r6cVar.e = sb2;
            d7cVar.g(r6cVar);
            d7cVar.c = t9c.a;
        }
    }
}
