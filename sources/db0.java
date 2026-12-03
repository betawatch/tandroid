// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class db0 extends jp7 {
    public final ip7 a;
    public final hp7 b;

    public db0(ip7 ip7Var, hp7 hp7Var) {
        this.a = ip7Var;
        this.b = hp7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof jp7) {
            jp7 jp7Var = (jp7) obj;
            ip7 ip7Var = this.a;
            if (ip7Var != null ? ip7Var.equals(((db0) jp7Var).a) : ((db0) jp7Var).a == null) {
                hp7 hp7Var = this.b;
                db0 db0Var = (db0) jp7Var;
                if (hp7Var != null ? hp7Var.equals(db0Var.b) : db0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        ip7 ip7Var = this.a;
        int hashCode = ((ip7Var == null ? 0 : ip7Var.hashCode()) ^ 1000003) * 1000003;
        hp7 hp7Var = this.b;
        return hashCode ^ (hp7Var != null ? hp7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
