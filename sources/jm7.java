// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jm7 {
    public final sm7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ xo3 e;

    public jm7(xo3 xo3Var, sm7 sm7Var, int i, int i2, int i3) {
        this.e = xo3Var;
        this.a = sm7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        sm7 sm7Var = this.a;
        sm7 sm7Var2 = sm7.h;
        int i = this.d;
        if (sm7Var != sm7Var2) {
            return i;
        }
        hl4 hl4Var = (hl4) this.e.c;
        jv3 jv3Var = (jv3) hl4Var.c;
        String str = (String) hl4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(jv3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sm7 sm7Var = this.a;
        sb.append(sm7Var);
        sb.append('(');
        hl4 hl4Var = (hl4) this.e.c;
        if (sm7Var == sm7.n) {
            jv3 jv3Var = (jv3) hl4Var.c;
            sb.append(jv3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) hl4Var.b;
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
