// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class en0 implements d16 {
    public static final en0 a = new en0();
    public static final vr8 b = new vr8("kotlin.Boolean", ur8.b);

    @Override // d16
    public final void b(z30 z30Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (z30Var.a) {
            z30Var.k(String.valueOf(booleanValue));
        } else {
            ((xk1) ((l41) z30Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // d16
    public final Object c(qrf qrfVar) {
        boolean z;
        boolean z2;
        b8c b8cVar = (b8c) qrfVar.d;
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

    @Override // d16
    public final bea d() {
        return b;
    }
}
