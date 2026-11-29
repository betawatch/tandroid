// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class t90 extends d13 {
    public final long a;
    public final String b;
    public final v90 c;
    public final fa0 d;
    public final ga0 e;
    public final ka0 f;

    public t90(long j, String str, v90 v90Var, fa0 fa0Var, ga0 ga0Var, ka0 ka0Var) {
        this.a = j;
        this.b = str;
        this.c = v90Var;
        this.d = fa0Var;
        this.e = ga0Var;
        this.f = ka0Var;
    }

    public final s90 a() {
        s90 s90Var = new s90();
        s90Var.a = this.a;
        s90Var.b = this.b;
        s90Var.c = this.c;
        s90Var.d = this.d;
        s90Var.e = this.e;
        s90Var.f = this.f;
        s90Var.g = (byte) 1;
        return s90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d13)) {
            return false;
        }
        t90 t90Var = (t90) ((d13) obj);
        if (this.a != t90Var.a || !this.b.equals(t90Var.b) || !this.c.equals(t90Var.c) || !this.d.equals(t90Var.d)) {
            return false;
        }
        ga0 ga0Var = t90Var.e;
        ga0 ga0Var2 = this.e;
        if (ga0Var2 == null) {
            if (ga0Var != null) {
                return false;
            }
        } else if (!ga0Var2.equals(ga0Var)) {
            return false;
        }
        ka0 ka0Var = t90Var.f;
        ka0 ka0Var2 = this.f;
        return ka0Var2 == null ? ka0Var == null : ka0Var2.equals(ka0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        ga0 ga0Var = this.e;
        int hashCode2 = (hashCode ^ (ga0Var == null ? 0 : ga0Var.hashCode())) * 1000003;
        ka0 ka0Var = this.f;
        return hashCode2 ^ (ka0Var != null ? ka0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
