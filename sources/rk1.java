// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rk1 {
    public static final qk1 b = new qk1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof rk1) {
            return this.a.equals(((rk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof pk1) {
            return ((pk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
