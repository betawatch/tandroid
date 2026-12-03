// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class qk1 {
    public static final pk1 b = new pk1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof qk1) {
            return this.a.equals(((qk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof ok1) {
            return ((ok1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
