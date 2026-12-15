// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class tm7 {
    public final cn7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ jp3 e;

    public tm7(jp3 jp3Var, cn7 cn7Var, int i, int i2, int i3) {
        this.e = jp3Var;
        this.a = cn7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        cn7 cn7Var = this.a;
        cn7 cn7Var2 = cn7.h;
        int i = this.d;
        if (cn7Var != cn7Var2) {
            return i;
        }
        tl4 tl4Var = (tl4) this.e.c;
        vv3 vv3Var = (vv3) tl4Var.c;
        String str = (String) tl4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(vv3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        cn7 cn7Var = this.a;
        sb.append(cn7Var);
        sb.append('(');
        tl4 tl4Var = (tl4) this.e.c;
        if (cn7Var == cn7.n) {
            vv3 vv3Var = (vv3) tl4Var.c;
            sb.append(vv3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) tl4Var.b;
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
