// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class cf3 {
    public final y39 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public cf3(y39 y39Var, int i, int i2) {
        v0f.a(y39Var, "Null dependency anInterface.");
        this.a = y39Var;
        this.b = i;
        this.c = i2;
    }

    public static cf3 a(y39 y39Var) {
        return new cf3(y39Var, 1, 0);
    }

    public static cf3 b(Class cls) {
        return new cf3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cf3)) {
            return false;
        }
        cf3 cf3Var = (cf3) obj;
        return this.a.equals(cf3Var.a) && this.b == cf3Var.b && this.c == cf3Var.c;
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
                j17.c(jl9.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return b00.k(sb, str, "}");
    }

    public cf3(int i, int i2, Class cls) {
        this(y39.a(cls), i, i2);
    }
}
