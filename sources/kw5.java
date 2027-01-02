// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class kw5 extends x1 {
    public final jw5 a = new jw5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public kw5(int i) {
        this.c = i;
    }

    @Override // x1
    public final void a(CharSequence charSequence) {
        StringBuilder sb = this.b;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // x1
    public final void d() {
        this.a.g = this.b.toString();
    }

    @Override // x1
    public final zl0 e() {
        return this.a;
    }

    @Override // x1
    public final ck2 h(cq3 cq3Var) {
        int i;
        int i2 = cq3Var.e;
        String str = cq3Var.a;
        int length = str.length();
        if (cq3Var.g < 4) {
            int i3 = i2;
            while (true) {
                if (i3 >= length) {
                    i = length - i2;
                    break;
                }
                if ('$' != str.charAt(i3)) {
                    i = i3 - i2;
                    break;
                }
                i3++;
            }
            int i4 = this.c;
            if (i == i4 && l6i.b(' ', str, i2 + i4, length) == length) {
                return new ck2(-1, -1, true);
            }
        }
        return ck2.a(cq3Var.b);
    }
}
