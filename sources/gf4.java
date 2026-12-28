// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class gf4 extends x1 {
    public final ff4 a;
    public String b;
    public final StringBuilder c;

    public gf4(char c, int i, int i2) {
        ff4 ff4Var = new ff4();
        this.a = ff4Var;
        this.c = new StringBuilder();
        ff4Var.g = c;
        ff4Var.h = i;
        ff4Var.i = i2;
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
        String a = a84.a(this.b.trim());
        ff4 ff4Var = this.a;
        ff4Var.j = a;
        ff4Var.k = this.c.toString();
    }

    @Override // x1
    public final im0 e() {
        return this.a;
    }

    @Override // x1
    public final km2 h(bt3 bt3Var) {
        int i = bt3Var.e;
        int i2 = bt3Var.b;
        String str = bt3Var.a;
        int i3 = bt3Var.g;
        ff4 ff4Var = this.a;
        if (i3 < 4) {
            char c = ff4Var.g;
            int i4 = ff4Var.h;
            int b = juh.b(c, str, i, str.length()) - i;
            if (b >= i4 && juh.c(i + b, str.length(), str) == str.length()) {
                return new km2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = ff4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return km2.a(i2);
    }
}
