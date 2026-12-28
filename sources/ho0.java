// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ho0 implements d46 {
    public static final ho0 a = new ho0();
    public static final cv8 b = new cv8("kotlin.Boolean", bv8.b);

    @Override // d46
    public final void b(d50 d50Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (d50Var.a) {
            d50Var.k(String.valueOf(booleanValue));
        } else {
            ((ll1) ((e51) d50Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // d46
    public final Object c(iii iiiVar) {
        boolean z;
        boolean z2;
        gxe gxeVar = (gxe) iiiVar.d;
        int w = gxeVar.w();
        String str = (String) gxeVar.f;
        if (w == str.length()) {
            gxe.n(gxeVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(w) == '\"') {
            w++;
            z = true;
        } else {
            z = false;
        }
        int s = gxeVar.s(w);
        if (s >= str.length() || s == -1) {
            gxe.n(gxeVar, "EOF", 0, 6);
            throw null;
        }
        int i = s + 1;
        int charAt = str.charAt(s) | ' ';
        if (charAt == 102) {
            gxeVar.g(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                gxe.n(gxeVar, "Expected valid boolean literal prefix, but had '" + gxeVar.l() + '\'', 0, 6);
                throw null;
            }
            gxeVar.g(i, "rue");
            z2 = true;
        }
        if (z) {
            if (gxeVar.b == str.length()) {
                gxe.n(gxeVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(gxeVar.b) != '\"') {
                gxe.n(gxeVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            gxeVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // d46
    public final uga d() {
        return b;
    }
}
