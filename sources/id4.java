// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class id4 extends y1 {
    public final hd4 a;
    public String b;
    public final StringBuilder c;

    public id4(char c, int i, int i2) {
        hd4 hd4Var = new hd4();
        this.a = hd4Var;
        this.c = new StringBuilder();
        hd4Var.g = c;
        hd4Var.h = i;
        hd4Var.i = i2;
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
        String a = w64.a(this.b.trim());
        hd4 hd4Var = this.a;
        hd4Var.j = a;
        hd4Var.k = this.c.toString();
    }

    @Override // y1
    public final el0 e() {
        return this.a;
    }

    @Override // y1
    public final hm2 h(nr3 nr3Var) {
        int i = nr3Var.e;
        int i2 = nr3Var.b;
        String str = nr3Var.a;
        int i3 = nr3Var.g;
        hd4 hd4Var = this.a;
        if (i3 < 4) {
            char c = hd4Var.g;
            int i4 = hd4Var.h;
            int b = a2f.b(c, str, i, str.length()) - i;
            if (b >= i4 && a2f.c(i + b, str.length(), str) == str.length()) {
                return new hm2(-1, -1, true);
            }
        }
        int length = str.length();
        for (int i5 = hd4Var.i; i5 > 0 && i2 < length && str.charAt(i2) == ' '; i5--) {
            i2++;
        }
        return hm2.a(i2);
    }
}
