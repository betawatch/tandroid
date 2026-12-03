// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class fn0 implements e16 {
    public static final fn0 a = new fn0();
    public static final vr8 b = new vr8("kotlin.Boolean", ur8.b);

    @Override // e16
    public final void b(a40 a40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (a40Var.a) {
            a40Var.k(String.valueOf(booleanValue));
        } else {
            ((yk1) ((m41) a40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // e16
    public final Object c(prf prfVar) {
        boolean z;
        boolean z2;
        b8c b8cVar = (b8c) prfVar.d;
        int t = b8cVar.t();
        String str = (String) b8cVar.f;
        if (t == str.length()) {
            b8c.m(b8cVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = b8cVar.r(t);
        if (r >= str.length() || r == -1) {
            b8c.m(b8cVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            b8cVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                b8c.m(b8cVar, "Expected valid boolean literal prefix, but had '" + b8cVar.k() + '\'', 0, 6);
                throw null;
            }
            b8cVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (b8cVar.b == str.length()) {
                b8c.m(b8cVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(b8cVar.b) != '\"') {
                b8c.m(b8cVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            b8cVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // e16
    public final bea d() {
        return b;
    }
}
