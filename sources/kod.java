// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
