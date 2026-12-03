// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class cb0 extends jp7 {
    public final ip7 a;
    public final hp7 b;

    public cb0(ip7 ip7Var, hp7 hp7Var) {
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
            if (ip7Var != null ? ip7Var.equals(((cb0) jp7Var).a) : ((cb0) jp7Var).a == null) {
                hp7 hp7Var = this.b;
                cb0 cb0Var = (cb0) jp7Var;
                if (hp7Var != null ? hp7Var.equals(cb0Var.b) : cb0Var.b == null) {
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
