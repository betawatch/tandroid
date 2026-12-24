// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ih3 {
    public final kb9 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public ih3(kb9 kb9Var, int i, int i2) {
        waf.a(kb9Var, "Null dependency anInterface.");
        this.a = kb9Var;
        this.b = i;
        this.c = i2;
    }

    public static ih3 a(kb9 kb9Var) {
        return new ih3(kb9Var, 1, 0);
    }

    public static ih3 b(Class cls) {
        return new ih3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ih3)) {
            return false;
        }
        ih3 ih3Var = (ih3) obj;
        return this.a.equals(ih3Var.a) && this.b == ih3Var.b && this.c == ih3Var.c;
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
                o67.b(nu9.k(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return o40.l(sb, str, "}");
    }

    public ih3(int i, int i2, Class cls) {
        this(kb9.a(cls), i, i2);
    }
}
