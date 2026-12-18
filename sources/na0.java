// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class na0 extends t33 {
    public final long a;
    public final String b;
    public final pa0 c;
    public final za0 d;
    public final ab0 e;
    public final eb0 f;

    public na0(long j, String str, pa0 pa0Var, za0 za0Var, ab0 ab0Var, eb0 eb0Var) {
        this.a = j;
        this.b = str;
        this.c = pa0Var;
        this.d = za0Var;
        this.e = ab0Var;
        this.f = eb0Var;
    }

    public final ma0 a() {
        ma0 ma0Var = new ma0();
        ma0Var.b = this.a;
        ma0Var.c = this.b;
        ma0Var.d = this.c;
        ma0Var.e = this.d;
        ma0Var.f = this.e;
        ma0Var.g = this.f;
        ma0Var.a = (byte) 1;
        return ma0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33)) {
            return false;
        }
        na0 na0Var = (na0) ((t33) obj);
        if (this.a != na0Var.a || !this.b.equals(na0Var.b) || !this.c.equals(na0Var.c) || !this.d.equals(na0Var.d)) {
            return false;
        }
        ab0 ab0Var = na0Var.e;
        ab0 ab0Var2 = this.e;
        if (ab0Var2 == null) {
            if (ab0Var != null) {
                return false;
            }
        } else if (!ab0Var2.equals(ab0Var)) {
            return false;
        }
        eb0 eb0Var = na0Var.f;
        eb0 eb0Var2 = this.f;
        return eb0Var2 == null ? eb0Var == null : eb0Var2.equals(eb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        ab0 ab0Var = this.e;
        int hashCode2 = (hashCode ^ (ab0Var == null ? 0 : ab0Var.hashCode())) * 1000003;
        eb0 eb0Var = this.f;
        return hashCode2 ^ (eb0Var != null ? eb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
