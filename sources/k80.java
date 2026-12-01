// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class k80 extends er2 {
    public final fa0 a;

    public k80(fa0 fa0Var) {
        dr2 dr2Var = dr2.a;
        this.a = fa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof er2)) {
            return false;
        }
        if (!this.a.equals(((k80) ((er2) obj)).a)) {
            return false;
        }
        Object obj2 = dr2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ dr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + dr2.a + "}";
    }
}
