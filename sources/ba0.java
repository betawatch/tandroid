// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ba0 extends zk2 {
    public final y90 a;

    public ba0(y90 y90Var) {
        this.a = y90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zk2)) {
            return false;
        }
        zk2 zk2Var = (zk2) obj;
        Object obj2 = yk2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((ba0) zk2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((yk2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + yk2.a + ", androidClientInfo=" + this.a + "}";
    }
}
