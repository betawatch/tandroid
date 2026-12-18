// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class u90 extends rt2 {
    public final pb0 a;

    public u90(pb0 pb0Var) {
        qt2 qt2Var = qt2.a;
        this.a = pb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rt2)) {
            return false;
        }
        if (!this.a.equals(((u90) ((rt2) obj)).a)) {
            return false;
        }
        Object obj2 = qt2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ qt2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + qt2.a + "}";
    }
}
