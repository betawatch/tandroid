// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class hm0 implements iy5 {
    public static final hm0 a = new hm0();
    public static final to8 b = new to8("kotlin.Boolean", so8.b);

    @Override // iy5
    public final void b(c30 c30Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (c30Var.a) {
            c30Var.k(String.valueOf(booleanValue));
        } else {
            ((yj1) ((o31) c30Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // iy5
    public final Object c(vnf vnfVar) {
        boolean z;
        boolean z2;
        u4c u4cVar = (u4c) vnfVar.d;
        int t = u4cVar.t();
        String str = (String) u4cVar.f;
        if (t == str.length()) {
            u4c.m(u4cVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = u4cVar.r(t);
        if (r >= str.length() || r == -1) {
            u4c.m(u4cVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            u4cVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                u4c.m(u4cVar, "Expected valid boolean literal prefix, but had '" + u4cVar.k() + '\'', 0, 6);
                throw null;
            }
            u4cVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (u4cVar.b == str.length()) {
                u4c.m(u4cVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(u4cVar.b) != '\"') {
                u4c.m(u4cVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            u4cVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // iy5
    public final bba d() {
        return b;
    }
}
