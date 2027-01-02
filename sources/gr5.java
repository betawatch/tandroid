// default package

import java.util.regex.Pattern;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class gr5 {
    public gn6 a;
    public wk6 b;
    public String c;
    public int d;

    public final String a(Pattern pattern) {
        gn6 gn6Var = this.a;
        gn6Var.g = this.d;
        String c = gn6Var.c(pattern);
        this.d = this.a.g;
        return c;
    }

    public wk6 b() {
        String a = a(qc0.e);
        String str = null;
        byte b = 1;
        if (a != null) {
            String n = sr2.n(1, 1, a);
            on5 on5Var = new on5("mailto:".concat(n), str, b);
            on5Var.b(new ure(n));
            return on5Var;
        }
        String a2 = a(qc0.f);
        if (a2 == null) {
            return null;
        }
        String n2 = sr2.n(1, 1, a2);
        on5 on5Var2 = new on5(n2, str, b);
        on5Var2.b(new ure(n2));
        return on5Var2;
    }

    public char c() {
        return '<';
    }

    public final void d() {
        gn6 gn6Var = this.a;
        gn6Var.g = this.d;
        gn6Var.c(gn6.k);
        this.d = this.a.g;
    }

    public final ure e(String str) {
        this.a.getClass();
        return new ure(str);
    }
}
