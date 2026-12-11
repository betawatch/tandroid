// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class k36 implements Comparable {
    public static final k36 b = new k36();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        k36 k36Var = (k36) obj;
        k36Var.getClass();
        return this.a - k36Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        k36 k36Var = obj instanceof k36 ? (k36) obj : null;
        return k36Var != null && this.a == k36Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
