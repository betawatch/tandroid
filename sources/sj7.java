// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class sj7 {
    public final bk7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ vn3 e;

    public sj7(vn3 vn3Var, bk7 bk7Var, int i, int i2, int i3) {
        this.e = vn3Var;
        this.a = bk7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        bk7 bk7Var = this.a;
        bk7 bk7Var2 = bk7.h;
        int i = this.d;
        if (bk7Var != bk7Var2) {
            return i;
        }
        wj4 wj4Var = (wj4) this.e.c;
        gu3 gu3Var = (gu3) wj4Var.c;
        String str = (String) wj4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(gu3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        bk7 bk7Var = this.a;
        sb.append(bk7Var);
        sb.append('(');
        wj4 wj4Var = (wj4) this.e.c;
        if (bk7Var == bk7.n) {
            gu3 gu3Var = (gu3) wj4Var.c;
            sb.append(gu3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) wj4Var.b;
            int i = this.d;
            int i2 = this.b;
            String substring = str.substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < substring.length(); i3++) {
                if (substring.charAt(i3) < ' ' || substring.charAt(i3) > '~') {
                    sb2.append('.');
                } else {
                    sb2.append(substring.charAt(i3));
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}
