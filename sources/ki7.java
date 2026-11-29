// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ki7 {
    public final ti7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ wn3 e;

    public ki7(wn3 wn3Var, ti7 ti7Var, int i, int i2, int i3) {
        this.e = wn3Var;
        this.a = ti7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        ti7 ti7Var = this.a;
        ti7 ti7Var2 = ti7.h;
        int i = this.d;
        if (ti7Var != ti7Var2) {
            return i;
        }
        bj4 bj4Var = (bj4) this.e.c;
        gu3 gu3Var = (gu3) bj4Var.c;
        String str = (String) bj4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(gu3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ti7 ti7Var = this.a;
        sb.append(ti7Var);
        sb.append('(');
        bj4 bj4Var = (bj4) this.e.c;
        if (ti7Var == ti7.n) {
            gu3 gu3Var = (gu3) bj4Var.c;
            sb.append(gu3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) bj4Var.b;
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
