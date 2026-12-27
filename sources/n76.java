// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class n76 extends x1 {
    public final m76 a = new m76();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public n76(int i) {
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
    public final yo2 h(bw3 bw3Var) {
        int i;
        int i2 = bw3Var.e;
        String str = bw3Var.a;
        int length = str.length();
        if (bw3Var.g < 4) {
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
            if (i == i4 && x1h.b(' ', str, i2 + i4, length) == length) {
                return new yo2(-1, -1, true);
            }
        }
        return yo2.a(bw3Var.b);
    }
}
