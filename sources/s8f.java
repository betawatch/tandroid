// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class s8f {
    public static final s8f d = new s8f(new iz1());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = ojf.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public s8f(iz1 iz1Var) {
        this.a = iz1Var.a;
        this.b = iz1Var.b;
        this.c = iz1Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s8f.class == obj.getClass()) {
            s8f s8fVar = (s8f) obj;
            if (this.a == s8fVar.a && this.b == s8fVar.b && this.c == s8fVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
