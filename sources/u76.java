// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class u76 extends x1 {
    public final t76 a = new t76();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public u76(int i) {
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
    public final hn0 e() {
        return this.a;
    }

    @Override // x1
    public final fp2 h(gw3 gw3Var) {
        int i;
        int i2 = gw3Var.e;
        String str = gw3Var.a;
        int length = str.length();
        if (gw3Var.g < 4) {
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
            if (i == i4 && uif.b(' ', str, i2 + i4, length) == length) {
                return new fp2(-1, -1, true);
            }
        }
        return fp2.a(gw3Var.b);
    }
}
