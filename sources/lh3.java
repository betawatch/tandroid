// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lh3 {
    public final j99 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public lh3(j99 j99Var, int i, int i2) {
        b7f.a(j99Var, "Null dependency anInterface.");
        this.a = j99Var;
        this.b = i;
        this.c = i2;
    }

    public static lh3 a(j99 j99Var) {
        return new lh3(j99Var, 1, 0);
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
                f57.a(ms9.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return o40.l(sb, str, "}");
    }

    public lh3(int i, int i2, Class cls) {
        this(j99.a(cls), i, i2);
    }
}
