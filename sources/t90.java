// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class t90 extends um2 {
    public final q90 a;

    public t90(q90 q90Var) {
        this.a = q90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof um2)) {
            return false;
        }
        um2 um2Var = (um2) obj;
        Object obj2 = tm2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((t90) um2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((tm2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + tm2.a + ", androidClientInfo=" + this.a + "}";
    }
}
