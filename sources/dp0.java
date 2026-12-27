// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class dp0 implements y96 {
    public static final dp0 a = new dp0();
    public static final p29 b = new p29("kotlin.Boolean", o29.b);

    @Override // y96
    public final void b(s50 s50Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (s50Var.a) {
            s50Var.k(String.valueOf(booleanValue));
        } else {
            ((vm1) ((g61) s50Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // y96
    public final Object c(mqh mqhVar) {
        boolean z;
        boolean z2;
        s4e s4eVar = (s4e) mqhVar.d;
        int v = s4eVar.v();
        String str = (String) s4eVar.f;
        if (v == str.length()) {
            s4e.m(s4eVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(v) == '\"') {
            v++;
            z = true;
        } else {
            z = false;
        }
        int r = s4eVar.r(v);
        if (r >= str.length() || r == -1) {
            s4e.m(s4eVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            s4eVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                s4e.m(s4eVar, "Expected valid boolean literal prefix, but had '" + s4eVar.k() + '\'', 0, 6);
                throw null;
            }
            s4eVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (s4eVar.b == str.length()) {
                s4e.m(s4eVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(s4eVar.b) != '\"') {
                s4e.m(s4eVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            s4eVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // y96
    public final ypa d() {
        return b;
    }
}
