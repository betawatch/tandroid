// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class jv5 {
    public dr6 a;
    public vo6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        dr6 dr6Var = this.a;
        dr6Var.g = this.d;
        String c = dr6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public vo6 b() {
        String a = a(cc0.e);
        String str = null;
        byte b = 1;
        if (a != null) {
            String m = lu2.m(1, 1, a);
            rr5 rr5Var = new rr5("mailto:".concat(m), str, b);
            rr5Var.b(new etb(m));
            return rr5Var;
        }
        String a2 = a(cc0.f);
        if (a2 == null) {
            return null;
        }
        String m2 = lu2.m(1, 1, a2);
        rr5 rr5Var2 = new rr5(m2, str, b);
        rr5Var2.b(new etb(m2));
        return rr5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        dr6 dr6Var = this.a;
        dr6Var.g = this.d;
        dr6Var.c(dr6.k);
        this.d = this.a.g;
    }

    public final etb e(String str) {
        this.a.getClass();
        return new etb(str);
    }
}
