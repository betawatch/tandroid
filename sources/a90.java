// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class a90 extends hr2 {
    public final va0 a;

    public a90(va0 va0Var) {
        gr2 gr2Var = gr2.a;
        this.a = va0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hr2)) {
            return false;
        }
        if (!this.a.equals(((a90) ((hr2) obj)).a)) {
            return false;
        }
        Object obj2 = gr2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ gr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + gr2.a + "}";
    }
}
