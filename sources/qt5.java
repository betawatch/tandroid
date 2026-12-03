// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class qt5 {
    public fp6 a;
    public ym6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        fp6 fp6Var = this.a;
        fp6Var.g = this.d;
        String c = fp6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public ym6 b() {
        String a = a(rb0.e);
        String str = null;
        byte b = 1;
        if (a != null) {
            String n = wt2.n(1, 1, a);
            yp5 yp5Var = new yp5("mailto:".concat(n), str, b);
            yp5Var.b(new oqb(n));
            return yp5Var;
        }
        String a2 = a(rb0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = wt2.n(1, 1, a2);
        yp5 yp5Var2 = new yp5(n2, str, b);
        yp5Var2.b(new oqb(n2));
        return yp5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        fp6 fp6Var = this.a;
        fp6Var.g = this.d;
        fp6Var.c(fp6.k);
        this.d = this.a.g;
    }

    public final oqb e(String str) {
        this.a.getClass();
        return new oqb(str);
    }
}
