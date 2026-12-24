// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class on0 implements h46 {
    public static final on0 a = new on0();
    public static final ex8 b = new ex8("kotlin.Boolean", dx8.b);

    @Override // h46
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((fl1) ((t41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // h46
    public final Object c(kzf kzfVar) {
        boolean z;
        boolean z2;
        bs6 bs6Var = (bs6) kzfVar.d;
        int w = bs6Var.w();
        String str = (String) bs6Var.f;
        if (w == str.length()) {
            bs6.m(bs6Var, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(w) == '\"') {
            w++;
            z = true;
        } else {
            z = false;
        }
        int u = bs6Var.u(w);
        if (u >= str.length() || u == -1) {
            bs6.m(bs6Var, "EOF", 0, 6);
            throw null;
        }
        int i = u + 1;
        int charAt = str.charAt(u) | ' ';
        if (charAt == 102) {
            bs6Var.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                bs6.m(bs6Var, "Expected valid boolean literal prefix, but had '" + bs6Var.k() + '\'', 0, 6);
                throw null;
            }
            bs6Var.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (bs6Var.b == str.length()) {
                bs6.m(bs6Var, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(bs6Var.b) != '\"') {
                bs6.m(bs6Var, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            bs6Var.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // h46
    public final nja d() {
        return b;
    }
}
