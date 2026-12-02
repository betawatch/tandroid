// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sj7 {
    public final bk7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ un3 e;

    public sj7(un3 un3Var, bk7 bk7Var, int i, int i2, int i3) {
        this.e = un3Var;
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
        fu3 fu3Var = (fu3) wj4Var.c;
        String str = (String) wj4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(fu3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        bk7 bk7Var = this.a;
        sb.append(bk7Var);
        sb.append('(');
        wj4 wj4Var = (wj4) this.e.c;
        if (bk7Var == bk7.n) {
            fu3 fu3Var = (fu3) wj4Var.c;
            sb.append(fu3Var.a[this.c].charset().displayName());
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
