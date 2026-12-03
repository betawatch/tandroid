// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class jpd extends bpd {
    public final i39 a;

    public jpd(i39 i39Var) {
        this.a = i39Var;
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
        return en4.x("Optional.of(", this.a.toString(), ")");
    }
}
