// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class nc4 extends y1 {
    public final mc4 a;
    public String b;
    public final StringBuilder c;

    public nc4(char c, int i, int i2) {
        mc4 mc4Var = new mc4();
        this.a = mc4Var;
        this.c = new StringBuilder();
        mc4Var.g = c;
        mc4Var.h = i;
        mc4Var.i = i2;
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
        String a = c64.a(this.b.trim());
        mc4 mc4Var = this.a;
        mc4Var.j = a;
        mc4Var.k = this.c.toString();
    }

    @Override // y1
    public final sk0 e() {
        return this.a;
    }

    @Override // y1
    public final tl2 h(uq3 uq3Var) {
        int i = uq3Var.e;
        int i2 = uq3Var.b;
        String str = uq3Var.a;
        int i3 = uq3Var.g;
        mc4 mc4Var = this.a;
        if (i3 < 4) {
            char c = mc4Var.g;
            int i4 = mc4Var.h;
            int b = b1f.b(c, str, i, str.length()) - i;
            if (b >= i4 && b1f.c(i + b, str.length(), str) == str.length()) {
                return new tl2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = mc4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return tl2.a(i2);
    }
}
