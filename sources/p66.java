// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class p66 extends x1 {
    public final o66 a = new o66();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public p66(int i) {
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
    public final hm0 e() {
        return this.a;
    }

    @Override // x1
    public final fo2 h(bv3 bv3Var) {
        int i;
        int i2 = bv3Var.e;
        String str = bv3Var.a;
        int length = str.length();
        if (bv3Var.g < 4) {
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
            if (i == i4 && phf.b(' ', str, i2 + i4, length) == length) {
                return new fo2(-1, -1, true);
            }
        }
        return fo2.a(bv3Var.b);
    }
}
