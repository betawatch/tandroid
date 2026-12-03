// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pg3 {
    public final s59 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public pg3(s59 s59Var, int i, int i2) {
        w2f.a(s59Var, "Null dependency anInterface.");
        this.a = s59Var;
        this.b = i;
        this.c = i2;
    }

    public static pg3 a(s59 s59Var) {
        return new pg3(s59Var, 1, 0);
    }

    public static pg3 b(Class cls) {
        return new pg3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pg3)) {
            return false;
        }
        pg3 pg3Var = (pg3) obj;
        return this.a.equals(pg3Var.a) && this.b == pg3Var.b && this.c == pg3Var.c;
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
                a37.c(cn9.k(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return z00.k(sb, str, "}");
    }

    public pg3(int i, int i2, Class cls) {
        this(s59.a(cls), i, i2);
    }
}
