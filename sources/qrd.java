// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qrd extends hrd {
    public final y59 a;

    public qrd(y59 y59Var) {
        this.a = y59Var;
    }

    @Override // hrd
    public final Object a() {
        return this.a;
    }

    @Override // hrd
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qrd) {
            return this.a.equals(((qrd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return ah4.y("Optional.of(", this.a.toString(), ")");
    }
}
