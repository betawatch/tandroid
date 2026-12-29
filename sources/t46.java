// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t46 implements Comparable {
    public static final t46 b = new t46();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        t46 t46Var = (t46) obj;
        t46Var.getClass();
        return this.a - t46Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        t46 t46Var = obj instanceof t46 ? (t46) obj : null;
        return t46Var != null && this.a == t46Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
