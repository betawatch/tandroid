// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
