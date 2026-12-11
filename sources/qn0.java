// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qn0 implements v26 {
    public static final qn0 a = new qn0();
    public static final iu8 b = new iu8("kotlin.Boolean", hu8.b);

    @Override // v26
    public final void b(k40 k40Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (k40Var.a) {
            k40Var.k(String.valueOf(booleanValue));
        } else {
            ((fl1) ((w41) k40Var.b).c).c(String.valueOf(booleanValue));
        }
    }

    @Override // v26
    public final Object c(vtf vtfVar) {
        boolean z;
        boolean z2;
        jac jacVar = (jac) vtfVar.d;
        int t = jacVar.t();
        String str = (String) jacVar.f;
        if (t == str.length()) {
            jac.m(jacVar, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(t) == '\"') {
            t++;
            z = true;
        } else {
            z = false;
        }
        int r = jacVar.r(t);
        if (r >= str.length() || r == -1) {
            jac.m(jacVar, "EOF", 0, 6);
            throw null;
        }
        int i = r + 1;
        int charAt = str.charAt(r) | ' ';
        if (charAt == 102) {
            jacVar.f(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                jac.m(jacVar, "Expected valid boolean literal prefix, but had '" + jacVar.k() + '\'', 0, 6);
                throw null;
            }
            jacVar.f(i, "rue");
            z2 = true;
        }
        if (z) {
            if (jacVar.b == str.length()) {
                jac.m(jacVar, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(jacVar.b) != '\"') {
                jac.m(jacVar, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            jacVar.b++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // v26
    public final gga d() {
        return b;
    }
}
