// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ot7 {
    public final xt7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ z63 e;

    public ot7(z63 z63Var, xt7 xt7Var, int i, int i2, int i3) {
        this.e = z63Var;
        this.a = xt7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        xt7 xt7Var = this.a;
        xt7 xt7Var2 = xt7.h;
        int i = this.d;
        if (xt7Var != xt7Var2) {
            return i;
        }
        tq4 tq4Var = (tq4) this.e.d;
        rz3 rz3Var = (rz3) tq4Var.c;
        String str = (String) tq4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(rz3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        xt7 xt7Var = this.a;
        sb.append(xt7Var);
        sb.append('(');
        tq4 tq4Var = (tq4) this.e.d;
        if (xt7Var == xt7.n) {
            rz3 rz3Var = (rz3) tq4Var.c;
            sb.append(rz3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) tq4Var.b;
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
