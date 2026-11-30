// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fnd extends xmd {
    public final n19 a;

    public fnd(n19 n19Var) {
        this.a = n19Var;
    }

    @Override // xmd
    public final Object a() {
        return this.a;
    }

    @Override // xmd
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fnd) {
            return this.a.equals(((fnd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return uv6.o("Optional.of(", this.a.toString(), ")");
    }
}
