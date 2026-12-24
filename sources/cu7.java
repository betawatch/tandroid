// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class cu7 {
    public final lu7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ b73 e;

    public cu7(b73 b73Var, lu7 lu7Var, int i, int i2, int i3) {
        this.e = b73Var;
        this.a = lu7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        lu7 lu7Var = this.a;
        lu7 lu7Var2 = lu7.h;
        int i = this.d;
        if (lu7Var != lu7Var2) {
            return i;
        }
        vq4 vq4Var = (vq4) this.e.d;
        tz3 tz3Var = (tz3) vq4Var.c;
        String str = (String) vq4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(tz3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        lu7 lu7Var = this.a;
        sb.append(lu7Var);
        sb.append('(');
        vq4 vq4Var = (vq4) this.e.d;
        if (lu7Var == lu7.n) {
            tz3 tz3Var = (tz3) vq4Var.c;
            sb.append(tz3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) vq4Var.b;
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
