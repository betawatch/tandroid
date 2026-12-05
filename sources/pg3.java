// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pg3 {
    public final c79 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public pg3(c79 c79Var, int i, int i2) {
        r4f.a(c79Var, "Null dependency anInterface.");
        this.a = c79Var;
        this.b = i;
        this.c = i2;
    }

    public static pg3 a(c79 c79Var) {
        return new pg3(c79Var, 1, 0);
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
                m37.b(io9.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return a10.k(sb, str, "}");
    }

    public pg3(int i, int i2, Class cls) {
        this(c79.a(cls), i, i2);
    }
}
