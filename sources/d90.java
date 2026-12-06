// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d90 extends wr2 {
    public final ya0 a;

    public d90(ya0 ya0Var) {
        vr2 vr2Var = vr2.a;
        this.a = ya0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wr2)) {
            return false;
        }
        if (!this.a.equals(((d90) ((wr2) obj)).a)) {
            return false;
        }
        Object obj2 = vr2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ vr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + vr2.a + "}";
    }
}
