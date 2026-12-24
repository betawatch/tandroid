// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class j90 extends ks2 {
    public final eb0 a;

    public j90(eb0 eb0Var) {
        js2 js2Var = js2.a;
        this.a = eb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ks2)) {
            return false;
        }
        if (!this.a.equals(((j90) ((ks2) obj)).a)) {
            return false;
        }
        Object obj2 = js2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ js2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + js2.a + "}";
    }
}
