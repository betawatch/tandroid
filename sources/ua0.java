// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ua0 extends su2 {
    public final pc0 a;

    public ua0(pc0 pc0Var) {
        ru2 ru2Var = ru2.a;
        this.a = pc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof su2)) {
            return false;
        }
        if (!this.a.equals(((ua0) ((su2) obj)).a)) {
            return false;
        }
        Object obj2 = ru2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ ru2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + ru2.a + "}";
    }
}
