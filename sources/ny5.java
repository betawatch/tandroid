// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ny5 extends x1 {
    public final my5 a = new my5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public ny5(int i) {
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
    public final cm0 e() {
        return this.a;
    }

    @Override // x1
    public final yk2 h(mr3 mr3Var) {
        int i;
        int i2 = mr3Var.e;
        String str = mr3Var.a;
        int length = str.length();
        if (mr3Var.g < 4) {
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
            if (i == i4 && z5i.b(' ', str, i2 + i4, length) == length) {
                return new yk2(-1, -1, true);
            }
        }
        return yk2.a(mr3Var.b);
    }
}
