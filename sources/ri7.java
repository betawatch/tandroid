// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ri7 {
    public final aj7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ cn3 e;

    public ri7(cn3 cn3Var, aj7 aj7Var, int i, int i2, int i3) {
        this.e = cn3Var;
        this.a = aj7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        aj7 aj7Var = this.a;
        aj7 aj7Var2 = aj7.h;
        int i = this.d;
        if (aj7Var != aj7Var2) {
            return i;
        }
        zi4 zi4Var = (zi4) this.e.c;
        lt3 lt3Var = (lt3) zi4Var.c;
        String str = (String) zi4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(lt3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        aj7 aj7Var = this.a;
        sb.append(aj7Var);
        sb.append('(');
        zi4 zi4Var = (zi4) this.e.c;
        if (aj7Var == aj7.n) {
            lt3 lt3Var = (lt3) zi4Var.c;
            sb.append(lt3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) zi4Var.b;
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
