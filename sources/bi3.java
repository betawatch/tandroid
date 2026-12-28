// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class bi3 {
    public final z89 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public bi3(z89 z89Var, int i, int i2) {
        hvh.a(z89Var, "Null dependency anInterface.");
        this.a = z89Var;
        this.b = i;
        this.c = i2;
    }

    public static bi3 a(z89 z89Var) {
        return new bi3(z89Var, 1, 0);
    }

    public static bi3 b(Class cls) {
        return new bi3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bi3)) {
            return false;
        }
        bi3 bi3Var = (bi3) obj;
        return this.a.equals(bi3Var.a) && this.b == bi3Var.b && this.c == bi3Var.c;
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
                yl7.j(emb.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return h50.k(sb, str, "}");
    }

    public bi3(int i, int i2, Class cls) {
        this(z89.a(cls), i, i2);
    }
}
