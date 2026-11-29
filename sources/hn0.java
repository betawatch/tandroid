// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hn0 implements dz5 {
    public static final hn0 a = new hn0();
    public static final cp8 b = new cp8("kotlin.Boolean", bp8.b);

    @Override // dz5
    public final void b(c40 c40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (c40Var.a) {
            c40Var.k(String.valueOf(booleanValue));
        } else {
            ((wk1) ((n41) c40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // dz5
    public final Object c(hof hofVar) {
        boolean z;
        boolean z2;
        e5c e5cVar = (e5c) hofVar.d;
        int t = e5cVar.t();
        String str = (String) e5cVar.f;
        if (t == str.length()) {
            e5c.m(e5cVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = e5cVar.r(t);
        if (r >= str.length() || r == -1) {
            e5c.m(e5cVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            e5cVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                e5c.m(e5cVar, "Expected valid boolean literal prefix, but had '" + e5cVar.k() + '\'', 0, 6);
                throw null;
            }
            e5cVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (e5cVar.b == str.length()) {
                e5c.m(e5cVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(e5cVar.b) != '\"') {
                e5c.m(e5cVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            e5cVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // dz5
    public final hba d() {
        return b;
    }
}
