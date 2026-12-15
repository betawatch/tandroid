// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class pe4 extends y1 {
    public final oe4 a;
    public String b;
    public final StringBuilder c;

    public pe4(char c, int i, int i2) {
        oe4 oe4Var = new oe4();
        this.a = oe4Var;
        this.c = new StringBuilder();
        oe4Var.g = c;
        oe4Var.h = i;
        oe4Var.i = i2;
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
        String a = u74.a(this.b.trim());
        oe4 oe4Var = this.a;
        oe4Var.j = a;
        oe4Var.k = this.c.toString();
    }

    @Override // y1
    public final rl0 e() {
        return this.a;
    }

    @Override // y1
    public final cn2 h(ms3 ms3Var) {
        int i = ms3Var.e;
        int i2 = ms3Var.b;
        String str = ms3Var.a;
        int i3 = ms3Var.g;
        oe4 oe4Var = this.a;
        if (i3 < 4) {
            char c = oe4Var.g;
            int i4 = oe4Var.h;
            int b = v6f.b(c, str, i, str.length()) - i;
            if (b >= i4 && v6f.c(i + b, str.length(), str) == str.length()) {
                return new cn2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = oe4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return cn2.a(i2);
    }
}
