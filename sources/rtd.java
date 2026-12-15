// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class rtd extends jtd {
    public final c79 a;

    public rtd(c79 c79Var) {
        this.a = c79Var;
    }

    @Override // jtd
    public final Object a() {
        return this.a;
    }

    @Override // jtd
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rtd) {
            return this.a.equals(((rtd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return io4.x("Optional.of(", this.a.toString(), ")");
    }
}
