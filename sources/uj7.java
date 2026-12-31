// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class uj7 {
    public final dk7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ c27 e;

    public uj7(c27 c27Var, dk7 dk7Var, int i, int i2, int i3) {
        this.e = c27Var;
        this.a = dk7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        dk7 dk7Var = this.a;
        dk7 dk7Var2 = dk7.h;
        int i = this.d;
        if (dk7Var != dk7Var2) {
            return i;
        }
        gk4 gk4Var = (gk4) this.e.d;
        xu3 xu3Var = (xu3) gk4Var.d;
        String str = (String) gk4Var.c;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(xu3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        dk7 dk7Var = this.a;
        sb.append(dk7Var);
        sb.append('(');
        gk4 gk4Var = (gk4) this.e.d;
        if (dk7Var == dk7.n) {
            xu3 xu3Var = (xu3) gk4Var.d;
            sb.append(xu3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) gk4Var.c;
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
