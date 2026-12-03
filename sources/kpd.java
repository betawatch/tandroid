// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
