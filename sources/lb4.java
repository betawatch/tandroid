// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lb4 extends x1 {
    public final kb4 a;
    public String b;
    public final StringBuilder c;

    public lb4(char c, int i, int i2) {
        kb4 kb4Var = new kb4();
        this.a = kb4Var;
        this.c = new StringBuilder();
        kb4Var.g = c;
        kb4Var.h = i;
        kb4Var.i = i2;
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
        String a = j44.a(this.b.trim());
        kb4 kb4Var = this.a;
        kb4Var.j = a;
        kb4Var.k = this.c.toString();
    }

    @Override // x1
    public final zl0 e() {
        return this.a;
    }

    @Override // x1
    public final ck2 h(cq3 cq3Var) {
        int i = cq3Var.e;
        int i2 = cq3Var.b;
        String str = cq3Var.a;
        int i3 = cq3Var.g;
        kb4 kb4Var = this.a;
        if (i3 < 4) {
            char c = kb4Var.g;
            int i4 = kb4Var.h;
            int b = l6i.b(c, str, i, str.length()) - i;
            if (b >= i4 && l6i.c(i + b, str.length(), str) == str.length()) {
                return new ck2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = kb4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return ck2.a(i2);
    }
}
