// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class pm1 {
    public static final om1 b = new om1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof pm1) {
            return this.a.equals(((pm1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof nm1) {
            return ((nm1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
