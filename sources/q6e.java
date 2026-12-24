// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class q6e extends i6e {
    public final pf9 a;

    public q6e(pf9 pf9Var) {
        this.a = pf9Var;
    }

    @Override // i6e
    public final Object a() {
        return this.a;
    }

    @Override // i6e
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q6e) {
            return this.a.equals(((q6e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return yz6.m("Optional.of(", this.a.toString(), ")");
    }
}
