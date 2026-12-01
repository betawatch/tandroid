// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sm0 implements j06 {
    public static final sm0 a = new sm0();
    public static final fr8 b = new fr8("kotlin.Boolean", er8.b);

    @Override // j06
    public final void b(m30 m30Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (m30Var.a) {
            m30Var.k(String.valueOf(booleanValue));
        } else {
            ((kk1) ((z31) m30Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // j06
    public final Object c(pqf pqfVar) {
        boolean z;
        boolean z2;
        g7c g7cVar = (g7c) pqfVar.d;
        int t = g7cVar.t();
        String str = (String) g7cVar.f;
        if (t == str.length()) {
            g7c.m(g7cVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = g7cVar.r(t);
        if (r >= str.length() || r == -1) {
            g7c.m(g7cVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            g7cVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                g7c.m(g7cVar, "Expected valid boolean literal prefix, but had '" + g7cVar.k() + '\'', 0, 6);
                throw null;
            }
            g7cVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (g7cVar.b == str.length()) {
                g7c.m(g7cVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(g7cVar.b) != '\"') {
                g7c.m(g7cVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            g7cVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // j06
    public final lda d() {
        return b;
    }
}
