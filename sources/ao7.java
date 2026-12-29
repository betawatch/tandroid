// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ao7 {
    public final jo7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ cc7 e;

    public ao7(cc7 cc7Var, jo7 jo7Var, int i, int i2, int i3) {
        this.e = cc7Var;
        this.a = jo7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        jo7 jo7Var = this.a;
        jo7 jo7Var2 = jo7.h;
        int i = this.d;
        if (jo7Var != jo7Var2) {
            return i;
        }
        tm4 tm4Var = (tm4) this.e.d;
        nw3 nw3Var = (nw3) tm4Var.d;
        String str = (String) tm4Var.c;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(nw3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        jo7 jo7Var = this.a;
        sb.append(jo7Var);
        sb.append('(');
        tm4 tm4Var = (tm4) this.e.d;
        if (jo7Var == jo7.n) {
            nw3 nw3Var = (nw3) tm4Var.d;
            sb.append(nw3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) tm4Var.c;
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
