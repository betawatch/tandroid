// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class el1 {
    public static final dl1 b = new dl1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof el1) {
            return this.a.equals(((el1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof cl1) {
            return ((cl1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
