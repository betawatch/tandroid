// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class p76 extends x1 {
    public final o76 a = new o76();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public p76(int i) {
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
    public final en0 e() {
        return this.a;
    }

    @Override // x1
    public final zo2 h(cw3 cw3Var) {
        int i;
        int i2 = cw3Var.e;
        String str = cw3Var.a;
        int length = str.length();
        if (cw3Var.g < 4) {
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
            if (i == i4 && j3h.b(' ', str, i2 + i4, length) == length) {
                return new zo2(-1, -1, true);
            }
        }
        return zo2.a(cw3Var.b);
    }
}
