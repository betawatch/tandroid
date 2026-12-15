// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class qn0 implements u36 {
    public static final qn0 a = new qn0();
    public static final mv8 b = new mv8("kotlin.Boolean", lv8.b);

    @Override // u36
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((il1) ((w41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // u36
    public final Object c(awf awfVar) {
        boolean z;
        boolean z2;
        lcc lccVar = (lcc) awfVar.d;
        int t = lccVar.t();
        String str = (String) lccVar.f;
        if (t == str.length()) {
            lcc.m(lccVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = lccVar.r(t);
        if (r >= str.length() || r == -1) {
            lcc.m(lccVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            lccVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                lcc.m(lccVar, "Expected valid boolean literal prefix, but had '" + lccVar.k() + '\'', 0, 6);
                throw null;
            }
            lccVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (lccVar.b == str.length()) {
                lcc.m(lccVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(lccVar.b) != '\"') {
                lcc.m(lccVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            lccVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // u36
    public final pha d() {
        return b;
    }
}
