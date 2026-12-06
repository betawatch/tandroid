// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class dl7 {
    public final ml7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ uo3 e;

    public dl7(uo3 uo3Var, ml7 ml7Var, int i, int i2, int i3) {
        this.e = uo3Var;
        this.a = ml7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        ml7 ml7Var = this.a;
        ml7 ml7Var2 = ml7.h;
        int i = this.d;
        if (ml7Var != ml7Var2) {
            return i;
        }
        dl4 dl4Var = (dl4) this.e.c;
        fv3 fv3Var = (fv3) dl4Var.c;
        String str = (String) dl4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(fv3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ml7 ml7Var = this.a;
        sb.append(ml7Var);
        sb.append('(');
        dl4 dl4Var = (dl4) this.e.c;
        if (ml7Var == ml7.n) {
            fv3 fv3Var = (fv3) dl4Var.c;
            sb.append(fv3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) dl4Var.b;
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
