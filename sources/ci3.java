// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ci3 {
    public final sa9 a;
    public final byte b;
    public final byte c;

    /* JADX WARN: Multi-variable type inference failed */
    public ci3(sa9 sa9Var, int i, int i2) {
        xyh.a(sa9Var, "Null dependency anInterface.");
        this.a = sa9Var;
        this.b = i;
        this.c = i2;
    }

    public static ci3 a(sa9 sa9Var) {
        return new ci3(sa9Var, 1, 0);
    }

    public static ci3 b(Class cls) {
        return new ci3(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ci3)) {
            return false;
        }
        ci3 ci3Var = (ci3) obj;
        return this.a.equals(ci3Var.a) && this.b == ci3Var.b && this.c == ci3Var.c;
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
                dn7.j(mob.j(b2, "Unsupported injection: "));
                return null;
            }
            str = "deferred";
        }
        return h50.k(sb, str, "}");
    }

    public ci3(int i, int i2, Class cls) {
        this(sa9.a(cls), i, i2);
    }
}
