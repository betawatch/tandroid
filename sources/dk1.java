// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class dk1 {
    public static final ck1 b = new ck1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof dk1) {
            return this.a.equals(((dk1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof bk1) {
            return ((bk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
