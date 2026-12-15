// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class j90 extends ms2 {
    public final eb0 a;

    public j90(eb0 eb0Var) {
        ls2 ls2Var = ls2.a;
        this.a = eb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ms2)) {
            return false;
        }
        if (!this.a.equals(((j90) ((ms2) obj)).a)) {
            return false;
        }
        Object obj2 = ls2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ ls2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + ls2.a + "}";
    }
}
