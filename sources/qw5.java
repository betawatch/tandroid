// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qw5 extends y1 {
    public final pw5 a = new pw5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public qw5(int i) {
        this.c = i;
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        StringBuilder sb = this.b;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // y1
    public final void d() {
        this.a.g = this.b.toString();
    }

    @Override // y1
    public final hl0 e() {
        return this.a;
    }

    @Override // y1
    public final xl2 h(tq3 tq3Var) {
        int i;
        int i2 = tq3Var.e;
        String str = tq3Var.a;
        int length = str.length();
        if (tq3Var.g < 4) {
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
            if (i == i4 && qye.b(' ', str, i2 + i4, length) == length) {
                return new xl2(-1, -1, true);
            }
        }
        return xl2.a(tq3Var.b);
    }
}
