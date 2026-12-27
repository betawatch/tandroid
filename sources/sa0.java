// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sa0 extends mu2 {
    public final nc0 a;

    public sa0(nc0 nc0Var) {
        lu2 lu2Var = lu2.a;
        this.a = nc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mu2)) {
            return false;
        }
        if (!this.a.equals(((sa0) ((mu2) obj)).a)) {
            return false;
        }
        Object obj2 = lu2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ lu2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + lu2.a + "}";
    }
}
