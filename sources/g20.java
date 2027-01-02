// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class g20 {
    public static final g20 d = new f20().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public g20(f20 f20Var) {
        this.a = f20Var.a;
        this.b = f20Var.b;
        this.c = f20Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g20.class != obj.getClass()) {
            return false;
        }
        g20 g20Var = (g20) obj;
        return this.a == g20Var.a && this.b == g20Var.b && this.c == g20Var.c;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
