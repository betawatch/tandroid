// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class pg3 {
    public final t59 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public pg3(t59 t59Var, int i, int i2) {
        x2f.a(t59Var, "Null dependency anInterface.");
        this.a = t59Var;
        this.b = i;
        this.c = i2;
    }

    public static pg3 a(t59 t59Var) {
        return new pg3(t59Var, 1, 0);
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
                b37.c(dn9.k(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return z00.k(sb, str, "}");
    }

    public pg3(int i, int i2, Class cls) {
        this(t59.a(cls), i, i2);
    }
}
