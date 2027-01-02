// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public enum r3f extends w3f {
    public r3f() {
        super("CdataSection", 66);
    }

    @Override // w3f
    public final void c(g1f g1fVar, yk1 yk1Var) {
        String c;
        StringBuilder sb = g1fVar.h;
        String[] strArr = yk1Var.h;
        char[] cArr = yk1Var.a;
        int p = yk1Var.p("]]>");
        if (p != -1) {
            c = yk1.c(cArr, strArr, yk1Var.e, p);
            yk1Var.e += p;
        } else {
            yk1Var.b();
            int i = yk1Var.e;
            c = yk1.c(cArr, strArr, i, yk1Var.c - i);
            yk1Var.e = yk1Var.c;
        }
        sb.append(c);
        if (yk1Var.k("]]>") || yk1Var.j()) {
            String sb2 = sb.toString();
            u0f u0fVar = new u0f(5, (byte) 2);
            u0fVar.e = sb2;
            g1fVar.g(u0fVar);
            g1fVar.c = w3f.a;
        }
    }
}
