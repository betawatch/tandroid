// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class fh7 {
    public final oh7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ lu6 e;

    public fh7(lu6 lu6Var, oh7 oh7Var, int i, int i2, int i3) {
        this.e = lu6Var;
        this.a = oh7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        oh7 oh7Var = this.a;
        oh7 oh7Var2 = oh7.h;
        int i = this.d;
        if (oh7Var != oh7Var2) {
            return i;
        }
        mi4 mi4Var = (mi4) this.e.d;
        nt3 nt3Var = (nt3) mi4Var.d;
        String str = (String) mi4Var.c;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(nt3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        oh7 oh7Var = this.a;
        sb.append(oh7Var);
        sb.append('(');
        mi4 mi4Var = (mi4) this.e.d;
        if (oh7Var == oh7.n) {
            nt3 nt3Var = (nt3) mi4Var.d;
            sb.append(nt3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) mi4Var.c;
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
