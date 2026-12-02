// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
