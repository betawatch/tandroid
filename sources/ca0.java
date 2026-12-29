// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ca0 extends yr2 {
    public final xb0 a;

    public ca0(xb0 xb0Var) {
        xr2 xr2Var = xr2.a;
        this.a = xb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yr2)) {
            return false;
        }
        if (!this.a.equals(((ca0) ((yr2) obj)).a)) {
            return false;
        }
        Object obj2 = xr2.a;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ xr2.a.hashCode();
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.a + ", productIdOrigin=" + xr2.a + "}";
    }
}
