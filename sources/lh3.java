// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class lh3 {
    public final m99 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public lh3(m99 m99Var, int i, int i2) {
        l7f.a(m99Var, "Null dependency anInterface.");
        this.a = m99Var;
        this.b = i;
        this.c = i2;
    }

    public static lh3 a(m99 m99Var) {
        return new lh3(m99Var, 1, 0);
    }

    public static lh3 b(Class cls) {
        return new lh3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof lh3)) {
            return false;
        }
        lh3 lh3Var = (lh3) obj;
        return this.a.equals(lh3Var.a) && this.b == lh3Var.b && this.c == lh3Var.c;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.a);
        sb.append(", type=");
        byte b = this.b;
        sb.append(b == 1 ? "required" : b == 0 ? "optional" : "set");
        sb.append(", injection=");
        byte b2 = this.c;
        if (b2 == 0) {
            str = "direct";
        } else if (b2 == 1) {
            str = "provider";
        } else {
            if (b2 != 2) {
                i57.a(ps9.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return o40.l(sb, str, "}");
    }

    public lh3(int i, int i2, Class cls) {
        this(m99.a(cls), i, i2);
    }
}
