// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ta0 extends vn2 {
    public final qa0 a;

    public ta0(qa0 qa0Var) {
        this.a = qa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vn2)) {
            return false;
        }
        vn2 vn2Var = (vn2) obj;
        Object obj2 = un2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((ta0) vn2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((un2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + un2.a + ", androidClientInfo=" + this.a + "}";
    }
}
