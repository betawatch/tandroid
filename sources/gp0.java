// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class gp0 implements fa6 {
    public static final gp0 a = new gp0();
    public static final u29 b = new u29("kotlin.Boolean", t29.b);

    @Override // fa6
    public final void b(u50 u50Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (u50Var.a) {
            u50Var.k(String.valueOf(booleanValue));
        } else {
            ((an1) ((l61) u50Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // fa6
    public final Object c(l7g l7gVar) {
        boolean z;
        boolean z2;
        rlc rlcVar = (rlc) l7gVar.d;
        int v = rlcVar.v();
        String str = (String) rlcVar.f;
        if (v == str.length()) {
            rlc.m(rlcVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(v) == '\"') {
            v++;
            z = true;
        } else {
            z = false;
        }
        int r = rlcVar.r(v);
        if (r >= str.length() || r == -1) {
            rlc.m(rlcVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            rlcVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                rlc.m(rlcVar, "Expected valid boolean literal prefix, but had '" + rlcVar.k() + '\'', 0, 6);
                throw null;
            }
            rlcVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (rlcVar.b == str.length()) {
                rlc.m(rlcVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(rlcVar.b) != '\"') {
                rlc.m(rlcVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            rlcVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // fa6
    public final fqa d() {
        return b;
    }
}
