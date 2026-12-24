// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class nb0 extends w43 {
    public final long a;
    public final String b;
    public final pb0 c;
    public final zb0 d;
    public final ac0 e;
    public final ec0 f;

    public nb0(long j, String str, pb0 pb0Var, zb0 zb0Var, ac0 ac0Var, ec0 ec0Var) {
        this.a = j;
        this.b = str;
        this.c = pb0Var;
        this.d = zb0Var;
        this.e = ac0Var;
        this.f = ec0Var;
    }

    public final mb0 a() {
        mb0 mb0Var = new mb0();
        mb0Var.b = this.a;
        mb0Var.c = this.b;
        mb0Var.d = this.c;
        mb0Var.e = this.d;
        mb0Var.f = this.e;
        mb0Var.g = this.f;
        mb0Var.a = (byte) 1;
        return mb0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w43)) {
            return false;
        }
        nb0 nb0Var = (nb0) ((w43) obj);
        if (this.a != nb0Var.a || !this.b.equals(nb0Var.b) || !this.c.equals(nb0Var.c) || !this.d.equals(nb0Var.d)) {
            return false;
        }
        ac0 ac0Var = nb0Var.e;
        ac0 ac0Var2 = this.e;
        if (ac0Var2 == null) {
            if (ac0Var != null) {
                return false;
            }
        } else if (!ac0Var2.equals(ac0Var)) {
            return false;
        }
        ec0 ec0Var = nb0Var.f;
        ec0 ec0Var2 = this.f;
        return ec0Var2 == null ? ec0Var == null : ec0Var2.equals(ec0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        ac0 ac0Var = this.e;
        int hashCode2 = (hashCode ^ (ac0Var == null ? 0 : ac0Var.hashCode())) * 1000003;
        ec0 ec0Var = this.f;
        return hashCode2 ^ (ec0Var != null ? ec0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
