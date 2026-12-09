// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pn0 implements x26 {
    public static final pn0 a = new pn0();
    public static final ru8 b = new ru8("kotlin.Boolean", qu8.b);

    @Override // x26
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((il1) ((w41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // x26
    public final Object c(duf dufVar) {
        boolean z;
        boolean z2;
        pac pacVar = (pac) dufVar.d;
        int t = pacVar.t();
        String str = (String) pacVar.f;
        if (t == str.length()) {
            pac.m(pacVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = pacVar.r(t);
        if (r >= str.length() || r == -1) {
            pac.m(pacVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            pacVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                pac.m(pacVar, "Expected valid boolean literal prefix, but had '" + pacVar.k() + '\'', 0, 6);
                throw null;
            }
            pacVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (pacVar.b == str.length()) {
                pac.m(pacVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(pacVar.b) != '\"') {
                pac.m(pacVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            pacVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // x26
    public final oga d() {
        return b;
    }
}
