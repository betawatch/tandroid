// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class lh3 {
    public final n99 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public lh3(n99 n99Var, int i, int i2) {
        n7f.a(n99Var, "Null dependency anInterface.");
        this.a = n99Var;
        this.b = i;
        this.c = i2;
    }

    public static lh3 a(n99 n99Var) {
        return new lh3(n99Var, 1, 0);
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
                j57.a(qs9.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return o40.l(sb, str, "}");
    }

    public lh3(int i, int i2, Class cls) {
        this(n99.a(cls), i, i2);
    }
}
