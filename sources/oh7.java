// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class oh7 {
    public final xh7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ zm3 e;

    public oh7(zm3 zm3Var, xh7 xh7Var, int i, int i2, int i3) {
        this.e = zm3Var;
        this.a = xh7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        xh7 xh7Var = this.a;
        xh7 xh7Var2 = xh7.h;
        int i = this.d;
        if (xh7Var != xh7Var2) {
            return i;
        }
        si4 si4Var = (si4) this.e.c;
        ht3 ht3Var = (ht3) si4Var.c;
        String str = (String) si4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(ht3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        xh7 xh7Var = this.a;
        sb.append(xh7Var);
        sb.append('(');
        si4 si4Var = (si4) this.e.c;
        if (xh7Var == xh7.n) {
            ht3 ht3Var = (ht3) si4Var.c;
            sb.append(ht3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) si4Var.b;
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
