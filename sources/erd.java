// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class erd extends vqd {
    public final z49 a;

    public erd(z49 z49Var) {
        this.a = z49Var;
    }

    @Override // vqd
    public final Object a() {
        return this.a;
    }

    @Override // vqd
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof erd) {
            return this.a.equals(((erd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return xg4.y("Optional.of(", this.a.toString(), ")");
    }
}
