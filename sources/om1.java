// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class om1 {
    public static final nm1 b = new nm1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof om1) {
            return this.a.equals(((om1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof mm1) {
            return ((mm1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
