// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class oe4 extends y1 {
    public final ne4 a;
    public String b;
    public final StringBuilder c;

    public oe4(char c, int i, int i2) {
        ne4 ne4Var = new ne4();
        this.a = ne4Var;
        this.c = new StringBuilder();
        ne4Var.g = c;
        ne4Var.h = i;
        ne4Var.i = i2;
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
            return;
        }
        StringBuilder sb = this.c;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // y1
    public final void d() {
        String a = t74.a(this.b.trim());
        ne4 ne4Var = this.a;
        ne4Var.j = a;
        ne4Var.k = this.c.toString();
    }

    @Override // y1
    public final rl0 e() {
        return this.a;
    }

    @Override // y1
    public final cn2 h(ls3 ls3Var) {
        int i = ls3Var.e;
        int i2 = ls3Var.b;
        String str = ls3Var.a;
        int i3 = ls3Var.g;
        ne4 ne4Var = this.a;
        if (i3 < 4) {
            char c = ne4Var.g;
            int i4 = ne4Var.h;
            int b = r6f.b(c, str, i, str.length()) - i;
            if (b >= i4 && r6f.c(i + b, str.length(), str) == str.length()) {
                return new cn2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = ne4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return cn2.a(i2);
    }
}
