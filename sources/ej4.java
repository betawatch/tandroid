// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ej4 extends x1 {
    public final dj4 a;
    public String b;
    public final StringBuilder c;

    public ej4(char c, int i, int i2) {
        dj4 dj4Var = new dj4();
        this.a = dj4Var;
        this.c = new StringBuilder();
        dj4Var.g = c;
        dj4Var.h = i;
        dj4Var.i = i2;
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
        String a = ub4.a(this.b.trim());
        dj4 dj4Var = this.a;
        dj4Var.j = a;
        dj4Var.k = this.c.toString();
    }

    @Override // x1
    public final hn0 e() {
        return this.a;
    }

    @Override // x1
    public final fp2 h(gw3 gw3Var) {
        int i = gw3Var.e;
        int i2 = gw3Var.b;
        String str = gw3Var.a;
        int i3 = gw3Var.g;
        dj4 dj4Var = this.a;
        if (i3 < 4) {
            char c = dj4Var.g;
            int i4 = dj4Var.h;
            int b = uif.b(c, str, i, str.length()) - i;
            if (b >= i4 && uif.c(i + b, str.length(), str) == str.length()) {
                return new fp2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = dj4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return fp2.a(i2);
    }
}
