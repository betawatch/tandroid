// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class a80 extends kq2 {
    public final v90 a;

    public a80(v90 v90Var) {
        jq2 jq2Var = jq2.a;
        this.a = v90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kq2)) {
            return false;
        }
        if (!this.a.equals(((a80) ((kq2) obj)).a)) {
            return false;
        }
        Object obj2 = jq2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ jq2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + jq2.a + "}";
    }
}
