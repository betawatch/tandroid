// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ua6 implements Comparable {
    public static final ua6 b = new ua6();
    public final int a = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ua6 ua6Var = (ua6) obj;
        ua6Var.getClass();
        return this.a - ua6Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        ua6 ua6Var = obj instanceof ua6 ? (ua6) obj : null;
        return ua6Var != null && this.a == ua6Var.a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "2.2.10";
    }
}
