// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class d16 {
    public vx6 a;
    public bv6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        vx6 vx6Var = this.a;
        vx6Var.g = this.d;
        String c = vx6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public bv6 b() {
        String a = a(oc0.e);
        String str = null;
        byte b = 1;
        if (a != null) {
            String n = xv2.n(1, 1, a);
            ix5 ix5Var = new ix5("mailto:".concat(n), str, b);
            ix5Var.b(new z2c(n));
            return ix5Var;
        }
        String a2 = a(oc0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = xv2.n(1, 1, a2);
        ix5 ix5Var2 = new ix5(n2, str, b);
        ix5Var2.b(new z2c(n2));
        return ix5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        vx6 vx6Var = this.a;
        vx6Var.g = this.d;
        vx6Var.c(vx6.k);
        this.d = this.a.g;
    }

    public final z2c e(String str) {
        this.a.getClass();
        return new z2c(str);
    }
}
