// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l46 implements Comparable {
    public static final l46 b = new l46();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        l46 l46Var = (l46) obj;
        l46Var.getClass();
        return this.a - l46Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        l46 l46Var = obj instanceof l46 ? (l46) obj : null;
        return l46Var != null && this.a == l46Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
