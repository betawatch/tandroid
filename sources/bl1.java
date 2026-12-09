// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
