// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hm0 implements lz5 {
    public static final hm0 a = new hm0();
    public static final bq8 b = new bq8("kotlin.Boolean", aq8.b);

    @Override // lz5
    public final void b(c30 c30Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (c30Var.a) {
            c30Var.k(String.valueOf(booleanValue));
        } else {
            ((yj1) ((o31) c30Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // lz5
    public final Object c(npf npfVar) {
        boolean z;
        boolean z2;
        b6c b6cVar = (b6c) npfVar.d;
        int t = b6cVar.t();
        String str = (String) b6cVar.f;
        if (t == str.length()) {
            b6c.m(b6cVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = b6cVar.r(t);
        if (r >= str.length() || r == -1) {
            b6c.m(b6cVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            b6cVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                b6c.m(b6cVar, "Expected valid boolean literal prefix, but had '" + b6cVar.k() + '\'', 0, 6);
                throw null;
            }
            b6cVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (b6cVar.b == str.length()) {
                b6c.m(b6cVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(b6cVar.b) != '\"') {
                b6c.m(b6cVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            b6cVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // lz5
    public final hca d() {
        return b;
    }
}
