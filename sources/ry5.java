// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ry5 extends y1 {
    public final qy5 a = new qy5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public ry5(int i) {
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
            if (i == i4 && a2f.b(' ', str, i2 + i4, length) == length) {
                return new hm2(-1, -1, true);
            }
        }
        return hm2.a(nr3Var.b);
    }
}
