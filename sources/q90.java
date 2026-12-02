// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class q90 extends u13 {
    public final long a;
    public final String b;
    public final s90 c;
    public final ca0 d;
    public final da0 e;
    public final ha0 f;

    public q90(long j, String str, s90 s90Var, ca0 ca0Var, da0 da0Var, ha0 ha0Var) {
        this.a = j;
        this.b = str;
        this.c = s90Var;
        this.d = ca0Var;
        this.e = da0Var;
        this.f = ha0Var;
    }

    public final p90 a() {
        p90 p90Var = new p90();
        p90Var.a = this.a;
        p90Var.b = this.b;
        p90Var.c = this.c;
        p90Var.d = this.d;
        p90Var.e = this.e;
        p90Var.f = this.f;
        p90Var.g = (byte) 1;
        return p90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u13)) {
            return false;
        }
        q90 q90Var = (q90) ((u13) obj);
        if (this.a != q90Var.a || !this.b.equals(q90Var.b) || !this.c.equals(q90Var.c) || !this.d.equals(q90Var.d)) {
            return false;
        }
        da0 da0Var = q90Var.e;
        da0 da0Var2 = this.e;
        if (da0Var2 == null) {
            if (da0Var != null) {
                return false;
            }
        } else if (!da0Var2.equals(da0Var)) {
            return false;
        }
        ha0 ha0Var = q90Var.f;
        ha0 ha0Var2 = this.f;
        return ha0Var2 == null ? ha0Var == null : ha0Var2.equals(ha0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        da0 da0Var = this.e;
        int hashCode2 = (hashCode ^ (da0Var == null ? 0 : da0Var.hashCode())) * 1000003;
        ha0 ha0Var = this.f;
        return hashCode2 ^ (ha0Var != null ? ha0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
