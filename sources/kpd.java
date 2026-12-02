// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class kpd extends cpd {
    public final i39 a;

    public kpd(i39 i39Var) {
        this.a = i39Var;
    }

    @Override // cpd
    public final Object a() {
        return this.a;
    }

    @Override // cpd
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kpd) {
            return this.a.equals(((kpd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return jg4.y("Optional.of(", this.a.toString(), ")");
    }
}
