// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class dp0 implements aa6 {
    public static final dp0 a = new dp0();
    public static final p39 b = new p39("kotlin.Boolean", o39.b);

    @Override // aa6
    public final void b(s50 s50Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (s50Var.a) {
            s50Var.k(String.valueOf(booleanValue));
        } else {
            ((wm1) ((h61) s50Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // aa6
    public final Object c(bsh bshVar) {
        boolean z;
        boolean z2;
        wx6 wx6Var = (wx6) bshVar.d;
        int y = wx6Var.y();
        String str = (String) wx6Var.f;
        if (y == str.length()) {
            wx6.m(wx6Var, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(y) == '\"') {
            y++;
            z = true;
        } else {
            z = false;
        }
        int u = wx6Var.u(y);
        if (u >= str.length() || u == -1) {
            wx6.m(wx6Var, "EOF", 0, 6);
            throw null;
        }
        int i = u + 1;
        int charAt = str.charAt(u) | ' ';
        if (charAt == 102) {
            wx6Var.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                wx6.m(wx6Var, "Expected valid boolean literal prefix, but had '" + wx6Var.k() + '\'', 0, 6);
                throw null;
            }
            wx6Var.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (wx6Var.b == str.length()) {
                wx6.m(wx6Var, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(wx6Var.b) != '\"') {
                wx6.m(wx6Var, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            wx6Var.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // aa6
    public final xqa d() {
        return b;
    }
}
