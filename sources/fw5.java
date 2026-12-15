// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class fw5 {
    public yr6 a;
    public rp6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        yr6 yr6Var = this.a;
        yr6Var.g = this.d;
        String c = yr6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public rp6 b() {
        String a = a(dc0.e);
        String str = null;
        byte b = 1;
        if (a != null) {
            String l = zu2.l(1, 1, a);
            ns5 ns5Var = new ns5("mailto:".concat(l), str, b);
            ns5Var.b(new uub(l));
            return ns5Var;
        }
        String a2 = a(dc0.f);
        if (a2 == null) {
            return null;
        }
        String l2 = zu2.l(1, 1, a2);
        ns5 ns5Var2 = new ns5(l2, str, b);
        ns5Var2.b(new uub(l2));
        return ns5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        yr6 yr6Var = this.a;
        yr6Var.g = this.d;
        yr6Var.c(yr6.k);
        this.d = this.a.g;
    }

    public final uub e(String str) {
        this.a.getClass();
        return new uub(str);
    }
}
