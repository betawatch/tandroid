// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class b39 {
    public final int a;
    public final boolean b;

    public b39(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b39.class != obj.getClass()) {
            return false;
        }
        b39 b39Var = (b39) obj;
        return this.a == b39Var.a && this.b == b39Var.b;
    }

    public final int hashCode() {
        return (this.a * 31) + (this.b ? 1 : 0);
    }
}
