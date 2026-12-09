// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class i90 extends bs2 {
    public final db0 a;

    public i90(db0 db0Var) {
        as2 as2Var = as2.a;
        this.a = db0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bs2)) {
            return false;
        }
        if (!this.a.equals(((i90) ((bs2) obj)).a)) {
            return false;
        }
        Object obj2 = as2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ as2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + as2.a + "}";
    }
}
