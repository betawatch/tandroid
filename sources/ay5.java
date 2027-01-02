// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ay5 {
    public static final ay5 d = new ay5();
    public final qg2 a = new qg2((byte) 27);
    public final hjh b = jqg.a;
    public final yhg c = new yhg((byte) 27);

    public final Object a(ry5 ry5Var, String str) {
        byte b;
        ry5Var.getClass();
        hm6 hm6Var = new hm6(str);
        Object l = new gti(this, kcg.c, hm6Var, ry5Var.d()).l(ry5Var);
        String str2 = (String) hm6Var.f;
        int i = hm6Var.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                hm6Var.b = i2;
                b = yyg.a(charAt);
                break;
            }
            i = i2;
        }
        hm6Var.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        hm6.s(hm6Var, "Expected EOF after parsing, but had " + str.charAt(hm6Var.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(ry5 ry5Var, Object obj) {
        char[] cArr;
        ry5Var.getClass();
        mk1 mk1Var = new mk1((byte) 1);
        lk1 lk1Var = lk1.c;
        synchronized (lk1Var) {
            wt wtVar = lk1Var.a;
            cArr = null;
            char[] cArr2 = (char[]) (wtVar.isEmpty() ? null : wtVar.removeLast());
            if (cArr2 != null) {
                lk1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        mk1Var.b = cArr;
        try {
            new x40(new n41((Object) mk1Var, (byte) 4), this, kcg.c, new x40[kcg.n.c()]).j(ry5Var, obj);
            return mk1Var.toString();
        } finally {
            mk1Var.b();
        }
    }
}
