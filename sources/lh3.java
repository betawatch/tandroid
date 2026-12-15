// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class lh3 {
    public final p99 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public lh3(p99 p99Var, int i, int i2) {
        p7f.a(p99Var, "Null dependency anInterface.");
        this.a = p99Var;
        this.b = i;
        this.c = i2;
    }

    public static lh3 a(p99 p99Var) {
        return new lh3(p99Var, 1, 0);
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
                l57.a(ss9.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return o40.l(sb, str, "}");
    }

    public lh3(int i, int i2, Class cls) {
        this(p99.a(cls), i, i2);
    }
}
