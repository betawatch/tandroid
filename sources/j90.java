// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
