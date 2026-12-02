// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
