// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class j80 extends jk2 {
    public final g80 a;

    public j80(g80 g80Var) {
        this.a = g80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jk2)) {
            return false;
        }
        jk2 jk2Var = (jk2) obj;
        Object obj2 = ik2.a;
        if (obj2.equals(obj2)) {
            return this.a.equals(((j80) jk2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((ik2.a.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + ik2.a + ", androidClientInfo=" + this.a + "}";
    }
}
