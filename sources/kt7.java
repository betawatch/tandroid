// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class kt7 {
    public final tt7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ s63 e;

    public kt7(s63 s63Var, tt7 tt7Var, int i, int i2, int i3) {
        this.e = s63Var;
        this.a = tt7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        tt7 tt7Var = this.a;
        tt7 tt7Var2 = tt7.h;
        int i = this.d;
        if (tt7Var != tt7Var2) {
            return i;
        }
        lq4 lq4Var = (lq4) this.e.d;
        mz3 mz3Var = (mz3) lq4Var.c;
        String str = (String) lq4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(mz3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        tt7 tt7Var = this.a;
        sb.append(tt7Var);
        sb.append('(');
        lq4 lq4Var = (lq4) this.e.d;
        if (tt7Var == tt7.n) {
            mz3 mz3Var = (mz3) lq4Var.c;
            sb.append(mz3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) lq4Var.b;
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
