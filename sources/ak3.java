// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ak3 {
    public final kg9 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public ak3(kg9 kg9Var, int i, int i2) {
        pif.a(kg9Var, "Null dependency anInterface.");
        this.a = kg9Var;
        this.b = i;
        this.c = i2;
    }

    public static ak3 a(kg9 kg9Var) {
        return new ak3(kg9Var, 1, 0);
    }

    public static ak3 b(Class cls) {
        return new ak3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ak3)) {
            return false;
        }
        ak3 ak3Var = (ak3) obj;
        return this.a.equals(ak3Var.a) && this.b == ak3Var.b && this.c == ak3Var.c;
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
                tr7.i(le9.l(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return y40.k(sb, str, "}");
    }

    public ak3(int i, int i2, Class cls) {
        this(kg9.a(cls), i, i2);
    }
}
