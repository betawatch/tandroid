// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class rd4 extends y1 {
    public final qd4 a;
    public String b;
    public final StringBuilder c;

    public rd4(char c, int i, int i2) {
        qd4 qd4Var = new qd4();
        this.a = qd4Var;
        this.c = new StringBuilder();
        qd4Var.g = c;
        qd4Var.h = i;
        qd4Var.i = i2;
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
        qd4 qd4Var = this.a;
        qd4Var.j = a;
        qd4Var.k = this.c.toString();
    }

    @Override // y1
    public final fl0 e() {
        return this.a;
    }

    @Override // y1
    public final hm2 h(pr3 pr3Var) {
        int i = pr3Var.e;
        int i2 = pr3Var.b;
        String str = pr3Var.a;
        int i3 = pr3Var.g;
        qd4 qd4Var = this.a;
        if (i3 < 4) {
            char c = qd4Var.g;
            int i4 = qd4Var.h;
            int b = v3f.b(c, str, i, str.length()) - i;
            if (b >= i4 && v3f.c(i + b, str.length(), str) == str.length()) {
                return new hm2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = qd4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return hm2.a(i2);
    }
}
