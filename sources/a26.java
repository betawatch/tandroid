// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class a26 {
    public ky6 a;
    public cw6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        ky6 ky6Var = this.a;
        ky6Var.g = this.d;
        String c = ky6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public cw6 b() {
        String a = a(md0.e);
        String str = null;
        byte b = 1;
        if (a != null) {
            String n = rw2.n(1, 1, a);
            ey5 ey5Var = new ey5("mailto:".concat(n), str, b);
            ey5Var.b(new wmd(n));
            return ey5Var;
        }
        String a2 = a(md0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = rw2.n(1, 1, a2);
        ey5 ey5Var2 = new ey5(n2, str, b);
        ey5Var2.b(new wmd(n2));
        return ey5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        ky6 ky6Var = this.a;
        ky6Var.g = this.d;
        ky6Var.c(ky6.k);
        this.d = this.a.g;
    }

    public final wmd e(String str) {
        this.a.getClass();
        return new wmd(str);
    }
}
