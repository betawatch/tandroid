// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class h90 extends fl2 {
    public final e90 a;

    public h90(e90 e90Var) {
        this.a = e90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fl2)) {
            return false;
        }
        fl2 fl2Var = (fl2) obj;
        Object obj2 = el2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((h90) fl2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((el2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + el2.a + ", androidClientInfo=" + this.a + "}";
    }
}
