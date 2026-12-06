// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h26 implements Comparable {
    public static final h26 b = new h26();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        h26 h26Var = (h26) obj;
        h26Var.getClass();
        return this.a - h26Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        h26 h26Var = obj instanceof h26 ? (h26) obj : null;
        return h26Var != null && this.a == h26Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
