// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ba0 extends e23 {
    public final long a;
    public final String b;
    public final da0 c;
    public final na0 d;
    public final oa0 e;
    public final sa0 f;

    public ba0(long j, String str, da0 da0Var, na0 na0Var, oa0 oa0Var, sa0 sa0Var) {
        this.a = j;
        this.b = str;
        this.c = da0Var;
        this.d = na0Var;
        this.e = oa0Var;
        this.f = sa0Var;
    }

    public final aa0 a() {
        aa0 aa0Var = new aa0();
        aa0Var.a = this.a;
        aa0Var.b = this.b;
        aa0Var.c = this.c;
        aa0Var.d = this.d;
        aa0Var.e = this.e;
        aa0Var.f = this.f;
        aa0Var.g = (byte) 1;
        return aa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e23)) {
            return false;
        }
        ba0 ba0Var = (ba0) ((e23) obj);
        if (this.a != ba0Var.a || !this.b.equals(ba0Var.b) || !this.c.equals(ba0Var.c) || !this.d.equals(ba0Var.d)) {
            return false;
        }
        oa0 oa0Var = ba0Var.e;
        oa0 oa0Var2 = this.e;
        if (oa0Var2 == null) {
            if (oa0Var != null) {
                return false;
            }
        } else if (!oa0Var2.equals(oa0Var)) {
            return false;
        }
        sa0 sa0Var = ba0Var.f;
        sa0 sa0Var2 = this.f;
        return sa0Var2 == null ? sa0Var == null : sa0Var2.equals(sa0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        oa0 oa0Var = this.e;
        int hashCode2 = (hashCode ^ (oa0Var == null ? 0 : oa0Var.hashCode())) * 1000003;
        sa0 sa0Var = this.f;
        return hashCode2 ^ (sa0Var != null ? sa0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
