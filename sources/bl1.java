// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
