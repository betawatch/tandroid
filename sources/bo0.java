// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class bo0 implements t06 {
    public static final bo0 a = new bo0();
    public static final wr8 b = new wr8("kotlin.Boolean", vr8.b);

    @Override // t06
    public final void b(y40 y40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (y40Var.a) {
            y40Var.k(String.valueOf(booleanValue));
        } else {
            ((tk1) ((t41) y40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // t06
    public final Object c(nti ntiVar) {
        boolean z;
        boolean z2;
        mo6 mo6Var = (mo6) ntiVar.d;
        int D = mo6Var.D();
        String str = (String) mo6Var.f;
        if (D == str.length()) {
            mo6.o(mo6Var, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(D) == '\"') {
            D++;
            z = true;
        } else {
            z = false;
        }
        int y = mo6Var.y(D);
        if (y >= str.length() || y == -1) {
            mo6.o(mo6Var, "EOF", 0, 6);
            throw null;
        }
        int i = y + 1;
        int charAt = str.charAt(y) | ' ';
        if (charAt == 102) {
            mo6Var.g(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                mo6.o(mo6Var, "Expected valid boolean literal prefix, but had '" + mo6Var.l() + '\'', 0, 6);
                throw null;
            }
            mo6Var.g(i, "rue");
            z2 = true;
        }
        if (z) {
            if (mo6Var.b == str.length()) {
                mo6.o(mo6Var, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(mo6Var.b) != '\"') {
                mo6.o(mo6Var, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            mo6Var.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // t06
    public final hca d() {
        return b;
    }
}
