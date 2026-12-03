// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class sy5 extends y1 {
    public final ry5 a = new ry5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public sy5(int i) {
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
    public final fl0 e() {
        return this.a;
    }

    @Override // y1
    public final im2 h(or3 or3Var) {
        int i;
        int i2 = or3Var.e;
        String str = or3Var.a;
        int length = str.length();
        if (or3Var.g < 4) {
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
                return new im2(-1, -1, true);
            }
        }
        return im2.a(or3Var.b);
    }
}
