// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ra0 extends pn2 {
    public final oa0 a;

    public ra0(oa0 oa0Var) {
        this.a = oa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pn2)) {
            return false;
        }
        pn2 pn2Var = (pn2) obj;
        Object obj2 = on2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((ra0) pn2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((on2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + on2.a + ", androidClientInfo=" + this.a + "}";
    }
}
