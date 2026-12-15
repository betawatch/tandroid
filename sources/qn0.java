// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class qn0 implements r36 {
    public static final qn0 a = new qn0();
    public static final iv8 b = new iv8("kotlin.Boolean", hv8.b);

    @Override // r36
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((il1) ((w41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // r36
    public final Object c(ovf ovfVar) {
        boolean z;
        boolean z2;
        ccc cccVar = (ccc) ovfVar.d;
        int t = cccVar.t();
        String str = (String) cccVar.f;
        if (t == str.length()) {
            ccc.m(cccVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = cccVar.r(t);
        if (r >= str.length() || r == -1) {
            ccc.m(cccVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            cccVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                ccc.m(cccVar, "Expected valid boolean literal prefix, but had '" + cccVar.k() + '\'', 0, 6);
                throw null;
            }
            cccVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (cccVar.b == str.length()) {
                ccc.m(cccVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(cccVar.b) != '\"') {
                ccc.m(cccVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            cccVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // r36
    public final lha d() {
        return b;
    }
}
