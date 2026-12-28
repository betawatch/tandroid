// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ca0 extends xr2 {
    public final xb0 a;

    public ca0(xb0 xb0Var) {
        wr2 wr2Var = wr2.a;
        this.a = xb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xr2)) {
            return false;
        }
        if (!this.a.equals(((ca0) ((xr2) obj)).a)) {
            return false;
        }
        Object obj2 = wr2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ wr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + wr2.a + "}";
    }
}
