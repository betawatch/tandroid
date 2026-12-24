// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ua0 extends uu2 {
    public final pc0 a;

    public ua0(pc0 pc0Var) {
        tu2 tu2Var = tu2.a;
        this.a = pc0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof uu2)) {
            return false;
        }
        if (!this.a.equals(((ua0) ((uu2) obj)).a)) {
            return false;
        }
        Object obj2 = tu2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ tu2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + tu2.a + "}";
    }
}
