// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class cz5 extends y1 {
    public final bz5 a = new bz5();
    public final StringBuilder b = new StringBuilder();
    public final int c;

    public cz5(int i) {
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
    public final hm2 h(pr3 pr3Var) {
        int i;
        int i2 = pr3Var.e;
        String str = pr3Var.a;
        int length = str.length();
        if (pr3Var.g < 4) {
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
            if (i == i4 && v3f.b(' ', str, i2 + i4, length) == length) {
                return new hm2(-1, -1, true);
            }
        }
        return hm2.a(pr3Var.b);
    }
}
