// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ho0 implements e46 {
    public static final ho0 a = new ho0();
    public static final vw8 b = new vw8("kotlin.Boolean", uw8.b);

    @Override // e46
    public final void b(d50 d50Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (d50Var.a) {
            d50Var.k(String.valueOf(booleanValue));
        } else {
            ((ml1) ((f51) d50Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // e46
    public final Object c(cmi cmiVar) {
        boolean z;
        boolean z2;
        fs6 fs6Var = (fs6) cmiVar.d;
        int z3 = fs6Var.z();
        String str = (String) fs6Var.f;
        if (z3 == str.length()) {
            fs6.n(fs6Var, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(z3) == '\"') {
            z3++;
            z = true;
        } else {
            z = false;
        }
        int v = fs6Var.v(z3);
        if (v >= str.length() || v == -1) {
            fs6.n(fs6Var, "EOF", 0, 6);
            throw null;
        }
        int i = v + 1;
        int charAt = str.charAt(v) | ' ';
        if (charAt == 102) {
            fs6Var.g(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                fs6.n(fs6Var, "Expected valid boolean literal prefix, but had '" + fs6Var.l() + '\'', 0, 6);
                throw null;
            }
            fs6Var.g(i, "rue");
            z2 = true;
        }
        if (z) {
            if (fs6Var.b == str.length()) {
                fs6.n(fs6Var, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(fs6Var.b) != '\"') {
                fs6.n(fs6Var, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            fs6Var.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // e46
    public final oia d() {
        return b;
    }
}
