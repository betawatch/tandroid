// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class bl1 {
    public static final al1 b = new al1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof bl1) {
            return this.a.equals(((bl1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof zk1) {
            return ((zk1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
