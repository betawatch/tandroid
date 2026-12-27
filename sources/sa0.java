// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sa0 extends lu2 {
    public final nc0 a;

    public sa0(nc0 nc0Var) {
        ku2 ku2Var = ku2.a;
        this.a = nc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lu2)) {
            return false;
        }
        if (!this.a.equals(((sa0) ((lu2) obj)).a)) {
            return false;
        }
        Object obj2 = ku2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ ku2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + ku2.a + "}";
    }
}
