// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class rj1 {
    public static final qj1 b = new qj1();
    public final Object a;

    public final boolean equals(Object obj) {
        if (obj instanceof rj1) {
            return this.a.equals(((rj1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof pj1) {
            return ((pj1) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
