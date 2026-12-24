// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ta0 extends xn2 {
    public final qa0 a;

    public ta0(qa0 qa0Var) {
        this.a = qa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xn2)) {
            return false;
        }
        xn2 xn2Var = (xn2) obj;
        Object obj2 = wn2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((ta0) xn2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((wn2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + wn2.a + ", androidClientInfo=" + this.a + "}";
    }
}
