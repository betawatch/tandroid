// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class hd4 extends y1 {
    public final gd4 a;
    public String b;
    public final StringBuilder c;

    public hd4(char c, int i, int i2) {
        gd4 gd4Var = new gd4();
        this.a = gd4Var;
        this.c = new StringBuilder();
        gd4Var.g = c;
        gd4Var.h = i;
        gd4Var.i = i2;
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
        String a = w64.a(this.b.trim());
        gd4 gd4Var = this.a;
        gd4Var.j = a;
        gd4Var.k = this.c.toString();
    }

    @Override // y1
    public final el0 e() {
        return this.a;
    }

    @Override // y1
    public final hm2 h(nr3 nr3Var) {
        int i = nr3Var.e;
        int i2 = nr3Var.b;
        String str = nr3Var.a;
        int i3 = nr3Var.g;
        gd4 gd4Var = this.a;
        if (i3 < 4) {
            char c = gd4Var.g;
            int i4 = gd4Var.h;
            int b = z1f.b(c, str, i, str.length()) - i;
            if (b >= i4 && z1f.c(i + b, str.length(), str) == str.length()) {
                return new hm2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = gd4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return hm2.a(i2);
    }
}
