// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class sm0 implements i06 {
    public static final sm0 a = new sm0();
    public static final gr8 b = new gr8("kotlin.Boolean", fr8.b);

    @Override // i06
    public final void b(m30 m30Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (m30Var.a) {
            m30Var.k(String.valueOf(booleanValue));
        } else {
            ((kk1) ((z31) m30Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // i06
    public final Object c(qqf qqfVar) {
        boolean z;
        boolean z2;
        i7c i7cVar = (i7c) qqfVar.d;
        int t = i7cVar.t();
        String str = (String) i7cVar.f;
        if (t == str.length()) {
            i7c.m(i7cVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = i7cVar.r(t);
        if (r >= str.length() || r == -1) {
            i7c.m(i7cVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            i7cVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                i7c.m(i7cVar, "Expected valid boolean literal prefix, but had '" + i7cVar.k() + '\'', 0, 6);
                throw null;
            }
            i7cVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (i7cVar.b == str.length()) {
                i7c.m(i7cVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(i7cVar.b) != '\"') {
                i7c.m(i7cVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            i7cVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // i06
    public final mda d() {
        return b;
    }
}
