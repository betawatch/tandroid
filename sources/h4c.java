// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public enum h4c extends m4c {
    public h4c() {
        super("CdataSection", 66);
    }

    @Override // m4c
    public final void c(w1c w1cVar, pl1 pl1Var) {
        String c;
        StringBuilder sb = w1cVar.h;
        String[] strArr = pl1Var.h;
        char[] cArr = pl1Var.a;
        int p = pl1Var.p("]]>");
        if (p != -1) {
            c = pl1.c(cArr, strArr, pl1Var.e, p);
            pl1Var.e += p;
        } else {
            pl1Var.b();
            int i = pl1Var.e;
            c = pl1.c(cArr, strArr, i, pl1Var.c - i);
            pl1Var.e = pl1Var.c;
        }
        sb.append(c);
        if (pl1Var.k("]]>") || pl1Var.j()) {
            String sb2 = sb.toString();
            k1c k1cVar = new k1c(5, (byte) 2);
            k1cVar.e = sb2;
            w1cVar.g(k1cVar);
            w1cVar.c = m4c.a;
        }
    }
}
