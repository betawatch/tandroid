// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qn0 implements w36 {
    public static final qn0 a = new qn0();
    public static final ov8 b = new ov8("kotlin.Boolean", nv8.b);

    @Override // w36
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((il1) ((w41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // w36
    public final Object c(cwf cwfVar) {
        boolean z;
        boolean z2;
        ncc nccVar = (ncc) cwfVar.d;
        int t = nccVar.t();
        String str = (String) nccVar.f;
        if (t == str.length()) {
            ncc.m(nccVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = nccVar.r(t);
        if (r >= str.length() || r == -1) {
            ncc.m(nccVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            nccVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                ncc.m(nccVar, "Expected valid boolean literal prefix, but had '" + nccVar.k() + '\'', 0, 6);
                throw null;
            }
            nccVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (nccVar.b == str.length()) {
                ncc.m(nccVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(nccVar.b) != '\"') {
                ncc.m(nccVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            nccVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // w36
    public final rha d() {
        return b;
    }
}
