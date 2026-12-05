// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class db0 extends up7 {
    public final tp7 a;
    public final sp7 b;

    public db0(tp7 tp7Var, sp7 sp7Var) {
        this.a = tp7Var;
        this.b = sp7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof up7) {
            up7 up7Var = (up7) obj;
            tp7 tp7Var = this.a;
            if (tp7Var != null ? tp7Var.equals(((db0) up7Var).a) : ((db0) up7Var).a == null) {
                sp7 sp7Var = this.b;
                db0 db0Var = (db0) up7Var;
                if (sp7Var != null ? sp7Var.equals(db0Var.b) : db0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        tp7 tp7Var = this.a;
        int hashCode = ((tp7Var == null ? 0 : tp7Var.hashCode()) ^ 1000003) * 1000003;
        sp7 sp7Var = this.b;
        return hashCode ^ (sp7Var != null ? sp7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
