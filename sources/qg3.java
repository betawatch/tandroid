// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class qg3 {
    public final t59 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public qg3(t59 t59Var, int i, int i2) {
        w2f.a(t59Var, "Null dependency anInterface.");
        this.a = t59Var;
        this.b = i;
        this.c = i2;
    }

    public static qg3 a(t59 t59Var) {
        return new qg3(t59Var, 1, 0);
    }

    public static qg3 b(Class cls) {
        return new qg3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qg3)) {
            return false;
        }
        qg3 qg3Var = (qg3) obj;
        return this.a.equals(qg3Var.a) && this.b == qg3Var.b && this.c == qg3Var.c;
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
                c37.c(ep9.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return a10.k(sb, str, "}");
    }

    public qg3(int i, int i2, Class cls) {
        this(t59.a(cls), i, i2);
    }
}
