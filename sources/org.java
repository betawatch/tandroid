// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class org extends grg {
    public final w29 a;

    public org(w29 w29Var) {
        this.a = w29Var;
    }

    @Override // grg
    public final Object a() {
        return this.a;
    }

    @Override // grg
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof org) {
            return this.a.equals(((org) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return zo6.o("Optional.of(", this.a.toString(), ")");
    }
}
