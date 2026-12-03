// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class jpd extends bpd {
    public final h39 a;

    public jpd(h39 h39Var) {
        this.a = h39Var;
    }

    @Override // bpd
    public final Object a() {
        return this.a;
    }

    @Override // bpd
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jpd) {
            return this.a.equals(((jpd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return ig4.y("Optional.of(", this.a.toString(), ")");
    }
}
