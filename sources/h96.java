// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class h96 {
    public static final h96 d = new h96();
    public final s63 a = new s63((byte) 19);
    public final hoh b = knf.a;
    public final al3 c = new al3((byte) 0);

    public final Object a(y96 y96Var, String str) {
        byte b;
        y96Var.getClass();
        s4e s4eVar = new s4e(str);
        Object l = new mqh(this, e9f.c, s4eVar, y96Var.d()).l(y96Var);
        String str2 = (String) s4eVar.f;
        int i = s4eVar.b;
        while (i != -1 && i < str2.length()) {
            int i2 = i + 1;
            char charAt = str2.charAt(i);
            if (charAt != ' ' && charAt != '\n' && charAt != '\r' && charAt != '\t') {
                s4eVar.b = i2;
                b = bwf.a(charAt);
                break;
            }
            i = i2;
        }
        s4eVar.b = str2.length();
        b = 10;
        if (b == 10) {
            return l;
        }
        s4e.m(s4eVar, "Expected EOF after parsing, but had " + str.charAt(s4eVar.b - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(y96 y96Var, Object obj) {
        char[] cArr;
        y96Var.getClass();
        vm1 vm1Var = new vm1((byte) 1);
        um1 um1Var = um1.c;
        synchronized (um1Var) {
            ju juVar = um1Var.a;
            cArr = null;
            char[] cArr2 = (char[]) (juVar.isEmpty() ? null : juVar.removeLast());
            if (cArr2 != null) {
                um1Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        vm1Var.b = cArr;
        try {
            new s50(new g61((Object) vm1Var, (byte) 3), this, e9f.c, new s50[e9f.n.c()]).j(y96Var, obj);
            return vm1Var.toString();
        } finally {
            vm1Var.b();
        }
    }
}
