// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ah3 {
    public final r89 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public ah3(r89 r89Var, int i, int i2) {
        q5f.a(r89Var, "Null dependency anInterface.");
        this.a = r89Var;
        this.b = i;
        this.c = i2;
    }

    public static ah3 a(r89 r89Var) {
        return new ah3(r89Var, 1, 0);
    }

    public static ah3 b(Class cls) {
        return new ah3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ah3)) {
            return false;
        }
        ah3 ah3Var = (ah3) obj;
        return this.a.equals(ah3Var.a) && this.b == ah3Var.b && this.c == ah3Var.c;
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
                w47.b(op9.k(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return k10.k(sb, str, "}");
    }

    public ah3(int i, int i2, Class cls) {
        this(r89.a(cls), i, i2);
    }
}
