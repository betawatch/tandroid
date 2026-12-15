// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qn0 implements t36 {
    public static final qn0 a = new qn0();
    public static final lv8 b = new lv8("kotlin.Boolean", kv8.b);

    @Override // t36
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((il1) ((w41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // t36
    public final Object c(yvf yvfVar) {
        boolean z;
        boolean z2;
        jcc jccVar = (jcc) yvfVar.d;
        int t = jccVar.t();
        String str = (String) jccVar.f;
        if (t == str.length()) {
            jcc.m(jccVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = jccVar.r(t);
        if (r >= str.length() || r == -1) {
            jcc.m(jccVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            jccVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                jcc.m(jccVar, "Expected valid boolean literal prefix, but had '" + jccVar.k() + '\'', 0, 6);
                throw null;
            }
            jccVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (jccVar.b == str.length()) {
                jcc.m(jccVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(jccVar.b) != '\"') {
                jcc.m(jccVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            jccVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // t36
    public final oha d() {
        return b;
    }
}
