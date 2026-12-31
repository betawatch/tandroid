// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public enum n3f extends s3f {
    public n3f() {
        super("CdataSection", 66);
    }

    @Override // s3f
    public final void c(c1f c1fVar, fl1 fl1Var) {
        String c;
        StringBuilder sb = c1fVar.h;
        String[] strArr = fl1Var.h;
        char[] cArr = fl1Var.a;
        int p = fl1Var.p("]]>");
        if (p != -1) {
            c = fl1.c(cArr, strArr, fl1Var.e, p);
            fl1Var.e += p;
        } else {
            fl1Var.b();
            int i = fl1Var.e;
            c = fl1.c(cArr, strArr, i, fl1Var.c - i);
            fl1Var.e = fl1Var.c;
        }
        sb.append(c);
        if (fl1Var.k("]]>") || fl1Var.j()) {
            String sb2 = sb.toString();
            q0f q0fVar = new q0f(5, (byte) 2);
            q0fVar.e = sb2;
            c1fVar.g(q0fVar);
            c1fVar.c = s3f.a;
        }
    }
}
