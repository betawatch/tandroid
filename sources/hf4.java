// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class hf4 extends x1 {
    public final gf4 a;
    public String b;
    public final StringBuilder c;

    public hf4(char c, int i, int i2) {
        gf4 gf4Var = new gf4();
        this.a = gf4Var;
        this.c = new StringBuilder();
        gf4Var.g = c;
        gf4Var.h = i;
        gf4Var.i = i2;
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
            return;
        }
        StringBuilder sb = this.c;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // x1
    public final void d() {
        String a = b84.a(this.b.trim());
        gf4 gf4Var = this.a;
        gf4Var.j = a;
        gf4Var.k = this.c.toString();
    }

    @Override // x1
    public final im0 e() {
        return this.a;
    }

    @Override // x1
    public final lm2 h(ct3 ct3Var) {
        int i = ct3Var.e;
        int i2 = ct3Var.b;
        String str = ct3Var.a;
        int i3 = ct3Var.g;
        gf4 gf4Var = this.a;
        if (i3 < 4) {
            char c = gf4Var.g;
            int i4 = gf4Var.h;
            int b = cyh.b(c, str, i, str.length()) - i;
            if (b >= i4 && cyh.c(i + b, str.length(), str) == str.length()) {
                return new lm2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = gf4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return lm2.a(i2);
    }
}
