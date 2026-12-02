// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
