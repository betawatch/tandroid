// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class me4 extends y1 {
    public final le4 a;
    public String b;
    public final StringBuilder c;

    public me4(char c, int i, int i2) {
        le4 le4Var = new le4();
        this.a = le4Var;
        this.c = new StringBuilder();
        le4Var.g = c;
        le4Var.h = i;
        le4Var.i = i2;
    }

    @Override // y1
    public final void a(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
            return;
        }
        StringBuilder sb = this.c;
        sb.append(charSequence);
        sb.append('\n');
    }

    @Override // y1
    public final void d() {
        String a = r74.a(this.b.trim());
        le4 le4Var = this.a;
        le4Var.j = a;
        le4Var.k = this.c.toString();
    }

    @Override // y1
    public final rl0 e() {
        return this.a;
    }

    @Override // y1
    public final cn2 h(js3 js3Var) {
        int i = js3Var.e;
        int i2 = js3Var.b;
        String str = js3Var.a;
        int i3 = js3Var.g;
        le4 le4Var = this.a;
        if (i3 < 4) {
            char c = le4Var.g;
            int i4 = le4Var.h;
            int b = h6f.b(c, str, i, str.length()) - i;
            if (b >= i4 && h6f.c(i + b, str.length(), str) == str.length()) {
                return new cn2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = le4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return cn2.a(i2);
    }
}
