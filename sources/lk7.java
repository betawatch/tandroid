// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class lk7 {
    public final uk7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ no3 e;

    public lk7(no3 no3Var, uk7 uk7Var, int i, int i2, int i3) {
        this.e = no3Var;
        this.a = uk7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        uk7 uk7Var = this.a;
        uk7 uk7Var2 = uk7.h;
        int i = this.d;
        if (uk7Var != uk7Var2) {
            return i;
        }
        pk4 pk4Var = (pk4) this.e.c;
        zu3 zu3Var = (zu3) pk4Var.c;
        String str = (String) pk4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(zu3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        uk7 uk7Var = this.a;
        sb.append(uk7Var);
        sb.append('(');
        pk4 pk4Var = (pk4) this.e.c;
        if (uk7Var == uk7.n) {
            zu3 zu3Var = (zu3) pk4Var.c;
            sb.append(zu3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) pk4Var.b;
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
