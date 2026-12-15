// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class gw5 {
    public zr6 a;
    public sp6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        zr6 zr6Var = this.a;
        zr6Var.g = this.d;
        String c = zr6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public sp6 b() {
        String a = a(dc0.e);
        String str = null;
        byte b = 1;
        if (a != null) {
            String l = zu2.l(1, 1, a);
            os5 os5Var = new os5("mailto:".concat(l), str, b);
            os5Var.b(new wub(l));
            return os5Var;
        }
        String a2 = a(dc0.f);
        if (a2 == null) {
            return null;
        }
        String l2 = zu2.l(1, 1, a2);
        os5 os5Var2 = new os5(l2, str, b);
        os5Var2.b(new wub(l2));
        return os5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        zr6 zr6Var = this.a;
        zr6Var.g = this.d;
        zr6Var.c(zr6.k);
        this.d = this.a.g;
    }

    public final wub e(String str) {
        this.a.getClass();
        return new wub(str);
    }
}
