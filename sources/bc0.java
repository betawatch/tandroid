// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class bc0 extends nm7 {
    public final mm7 a;
    public final lm7 b;

    public bc0(mm7 mm7Var, lm7 lm7Var) {
        this.a = mm7Var;
        this.b = lm7Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof nm7) {
            nm7 nm7Var = (nm7) obj;
            mm7 mm7Var = this.a;
            if (mm7Var != null ? mm7Var.equals(((bc0) nm7Var).a) : ((bc0) nm7Var).a == null) {
                lm7 lm7Var = this.b;
                bc0 bc0Var = (bc0) nm7Var;
                if (lm7Var != null ? lm7Var.equals(bc0Var.b) : bc0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        mm7 mm7Var = this.a;
        int hashCode = ((mm7Var == null ? 0 : mm7Var.hashCode()) ^ 1000003) * 1000003;
        lm7 lm7Var = this.b;
        return hashCode ^ (lm7Var != null ? lm7Var.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
