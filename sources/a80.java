// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a80 extends lq2 {
    public final v90 a;

    public a80(v90 v90Var) {
        kq2 kq2Var = kq2.a;
        this.a = v90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lq2)) {
            return false;
        }
        if (!this.a.equals(((a80) ((lq2) obj)).a)) {
            return false;
        }
        Object obj2 = kq2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ kq2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + kq2.a + "}";
    }
}
