// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rb4 extends y1 {
    public final qb4 a;
    public String b;
    public final StringBuilder c;

    public rb4(char c, int i, int i2) {
        qb4 qb4Var = new qb4();
        this.a = qb4Var;
        this.c = new StringBuilder();
        qb4Var.g = c;
        qb4Var.h = i;
        qb4Var.i = i2;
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
        String a = g54.a(this.b.trim());
        qb4 qb4Var = this.a;
        qb4Var.j = a;
        qb4Var.k = this.c.toString();
    }

    @Override // y1
    public final hk0 e() {
        return this.a;
    }

    @Override // y1
    public final al2 h(zp3 zp3Var) {
        int i = zp3Var.e;
        int i2 = zp3Var.b;
        String str = zp3Var.a;
        int i3 = zp3Var.g;
        qb4 qb4Var = this.a;
        if (i3 < 4) {
            char c = qb4Var.g;
            int i4 = qb4Var.h;
            int b = yze.b(c, str, i, str.length()) - i;
            if (b >= i4 && yze.c(i + b, str.length(), str) == str.length()) {
                return new al2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = qb4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return al2.a(i2);
    }
}
