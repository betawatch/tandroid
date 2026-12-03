// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qy5 extends y1 {
    public final py5 a = new py5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public qy5(int i) {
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
    public final el0 e() {
        return this.a;
    }

    @Override // y1
    public final hm2 h(nr3 nr3Var) {
        int i;
        int i2 = nr3Var.e;
        String str = nr3Var.a;
        int length = str.length();
        if (nr3Var.g < 4) {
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
            if (i == i4 && z1f.b(' ', str, i2 + i4, length) == length) {
                return new hm2(-1, -1, true);
            }
        }
        return hm2.a(nr3Var.b);
    }
}
