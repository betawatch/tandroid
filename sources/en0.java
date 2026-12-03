// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class en0 implements c16 {
    public static final en0 a = new en0();
    public static final ur8 b = new ur8("kotlin.Boolean", tr8.b);

    @Override // c16
    public final void b(z30 z30Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (z30Var.a) {
            z30Var.k(String.valueOf(booleanValue));
        } else {
            ((xk1) ((l41) z30Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // c16
    public final Object c(prf prfVar) {
        boolean z;
        boolean z2;
        a8c a8cVar = (a8c) prfVar.d;
        int t = a8cVar.t();
        String str = (String) a8cVar.f;
        if (t == str.length()) {
            a8c.m(a8cVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = a8cVar.r(t);
        if (r >= str.length() || r == -1) {
            a8c.m(a8cVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            a8cVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                a8c.m(a8cVar, "Expected valid boolean literal prefix, but had '" + a8cVar.k() + '\'', 0, 6);
                throw null;
            }
            a8cVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (a8cVar.b == str.length()) {
                a8c.m(a8cVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(a8cVar.b) != '\"') {
                a8c.m(a8cVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            a8cVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // c16
    public final aea d() {
        return b;
    }
}
