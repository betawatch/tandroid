// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ra0 extends on2 {
    public final oa0 a;

    public ra0(oa0 oa0Var) {
        this.a = oa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof on2)) {
            return false;
        }
        on2 on2Var = (on2) obj;
        Object obj2 = nn2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((ra0) on2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((nn2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + nn2.a + ", androidClientInfo=" + this.a + "}";
    }
}
