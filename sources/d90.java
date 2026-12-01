// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class d90 extends b13 {
    public final long a;
    public final String b;
    public final f90 c;
    public final p90 d;
    public final q90 e;
    public final u90 f;

    public d90(long j, String str, f90 f90Var, p90 p90Var, q90 q90Var, u90 u90Var) {
        this.a = j;
        this.b = str;
        this.c = f90Var;
        this.d = p90Var;
        this.e = q90Var;
        this.f = u90Var;
    }

    public final c90 a() {
        c90 c90Var = new c90();
        c90Var.a = this.a;
        c90Var.b = this.b;
        c90Var.c = this.c;
        c90Var.d = this.d;
        c90Var.e = this.e;
        c90Var.f = this.f;
        c90Var.g = (byte) 1;
        return c90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b13)) {
            return false;
        }
        d90 d90Var = (d90) ((b13) obj);
        if (this.a != d90Var.a || !this.b.equals(d90Var.b) || !this.c.equals(d90Var.c) || !this.d.equals(d90Var.d)) {
            return false;
        }
        q90 q90Var = d90Var.e;
        q90 q90Var2 = this.e;
        if (q90Var2 == null) {
            if (q90Var != null) {
                return false;
            }
        } else if (!q90Var2.equals(q90Var)) {
            return false;
        }
        u90 u90Var = d90Var.f;
        u90 u90Var2 = this.f;
        return u90Var2 == null ? u90Var == null : u90Var2.equals(u90Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        q90 q90Var = this.e;
        int hashCode2 = (hashCode ^ (q90Var == null ? 0 : q90Var.hashCode())) * 1000003;
        u90 u90Var = this.f;
        return hashCode2 ^ (u90Var != null ? u90Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
