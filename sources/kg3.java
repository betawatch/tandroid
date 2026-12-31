// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kg3 {
    public final k59 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public kg3(k59 k59Var, int i, int i2) {
        d7i.a(k59Var, "Null dependency anInterface.");
        this.a = k59Var;
        this.b = i;
        this.c = i2;
    }

    public static kg3 a(k59 k59Var) {
        return new kg3(k59Var, 1, 0);
    }

    public static kg3 b(Class cls) {
        return new kg3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kg3)) {
            return false;
        }
        kg3 kg3Var = (kg3) obj;
        return this.a.equals(kg3Var.a) && this.b == kg3Var.b && this.c == kg3Var.c;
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
                xi7.j(loa.k(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return c50.k(sb, str, "}");
    }

    public kg3(int i, int i2, Class cls) {
        this(k59.a(cls), i, i2);
    }
}
