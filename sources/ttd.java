// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ttd extends ltd {
    public final d79 a;

    public ttd(d79 d79Var) {
        this.a = d79Var;
    }

    @Override // ltd
    public final Object a() {
        return this.a;
    }

    @Override // ltd
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ttd) {
            return this.a.equals(((ttd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return jo4.x("Optional.of(", this.a.toString(), ")");
    }
}
