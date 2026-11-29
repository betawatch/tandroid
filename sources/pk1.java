// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pk1 {
    public static final ok1 b = new ok1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof pk1) {
            return this.a.equals(((pk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof nk1) {
            return ((nk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
