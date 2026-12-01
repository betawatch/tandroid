// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class kod extends cod {
    public final r29 a;

    public kod(r29 r29Var) {
        this.a = r29Var;
    }

    @Override // cod
    public final Object a() {
        return this.a;
    }

    @Override // cod
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kod) {
            return this.a.equals(((kod) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return rw6.o("Optional.of(", this.a.toString(), ")");
    }
}
