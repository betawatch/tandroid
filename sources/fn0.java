// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fn0 implements n16 {
    public static final fn0 a = new fn0();
    public static final ft8 b = new ft8("kotlin.Boolean", et8.b);

    @Override // n16
    public final void b(a40 a40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (a40Var.a) {
            a40Var.k(String.valueOf(booleanValue));
        } else {
            ((xk1) ((m41) a40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // n16
    public final Object c(etf etfVar) {
        boolean z;
        boolean z2;
        p9c p9cVar = (p9c) etfVar.d;
        int t = p9cVar.t();
        String str = (String) p9cVar.f;
        if (t == str.length()) {
            p9c.m(p9cVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = p9cVar.r(t);
        if (r >= str.length() || r == -1) {
            p9c.m(p9cVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            p9cVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                p9c.m(p9cVar, "Expected valid boolean literal prefix, but had '" + p9cVar.k() + '\'', 0, 6);
                throw null;
            }
            p9cVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (p9cVar.b == str.length()) {
                p9c.m(p9cVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(p9cVar.b) != '\"') {
                p9c.m(p9cVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            p9cVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // n16
    public final ifa d() {
        return b;
    }
}
