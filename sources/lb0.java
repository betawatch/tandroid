// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lb0 extends n43 {
    public final long a;
    public final String b;
    public final nb0 c;
    public final xb0 d;
    public final yb0 e;
    public final cc0 f;

    public lb0(long j, String str, nb0 nb0Var, xb0 xb0Var, yb0 yb0Var, cc0 cc0Var) {
        this.a = j;
        this.b = str;
        this.c = nb0Var;
        this.d = xb0Var;
        this.e = yb0Var;
        this.f = cc0Var;
    }

    public final kb0 a() {
        kb0 kb0Var = new kb0();
        kb0Var.b = this.a;
        kb0Var.c = this.b;
        kb0Var.d = this.c;
        kb0Var.e = this.d;
        kb0Var.f = this.e;
        kb0Var.g = this.f;
        kb0Var.a = (byte) 1;
        return kb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n43)) {
            return false;
        }
        lb0 lb0Var = (lb0) ((n43) obj);
        if (this.a != lb0Var.a || !this.b.equals(lb0Var.b) || !this.c.equals(lb0Var.c) || !this.d.equals(lb0Var.d)) {
            return false;
        }
        yb0 yb0Var = lb0Var.e;
        yb0 yb0Var2 = this.e;
        if (yb0Var2 == null) {
            if (yb0Var != null) {
                return false;
            }
        } else if (!yb0Var2.equals(yb0Var)) {
            return false;
        }
        cc0 cc0Var = lb0Var.f;
        cc0 cc0Var2 = this.f;
        return cc0Var2 == null ? cc0Var == null : cc0Var2.equals(cc0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        yb0 yb0Var = this.e;
        int hashCode2 = (hashCode ^ (yb0Var == null ? 0 : yb0Var.hashCode())) * 1000003;
        cc0 cc0Var = this.f;
        return hashCode2 ^ (cc0Var != null ? cc0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
