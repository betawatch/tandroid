// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class ba0 extends al2 {
    public final y90 a;

    public ba0(y90 y90Var) {
        this.a = y90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof al2)) {
            return false;
        }
        al2 al2Var = (al2) obj;
        Object obj2 = zk2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((ba0) al2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((zk2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + zk2.a + ", androidClientInfo=" + this.a + "}";
    }
}
