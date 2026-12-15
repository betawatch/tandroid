// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ca0 extends o23 {
    public final long a;
    public final String b;
    public final ea0 c;
    public final oa0 d;
    public final pa0 e;
    public final ta0 f;

    public ca0(long j, String str, ea0 ea0Var, oa0 oa0Var, pa0 pa0Var, ta0 ta0Var) {
        this.a = j;
        this.b = str;
        this.c = ea0Var;
        this.d = oa0Var;
        this.e = pa0Var;
        this.f = ta0Var;
    }

    public final ba0 a() {
        ba0 ba0Var = new ba0();
        ba0Var.a = this.a;
        ba0Var.b = this.b;
        ba0Var.c = this.c;
        ba0Var.d = this.d;
        ba0Var.e = this.e;
        ba0Var.f = this.f;
        ba0Var.g = (byte) 1;
        return ba0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o23)) {
            return false;
        }
        ca0 ca0Var = (ca0) ((o23) obj);
        if (this.a != ca0Var.a || !this.b.equals(ca0Var.b) || !this.c.equals(ca0Var.c) || !this.d.equals(ca0Var.d)) {
            return false;
        }
        pa0 pa0Var = ca0Var.e;
        pa0 pa0Var2 = this.e;
        if (pa0Var2 == null) {
            if (pa0Var != null) {
                return false;
            }
        } else if (!pa0Var2.equals(pa0Var)) {
            return false;
        }
        ta0 ta0Var = ca0Var.f;
        ta0 ta0Var2 = this.f;
        return ta0Var2 == null ? ta0Var == null : ta0Var2.equals(ta0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        pa0 pa0Var = this.e;
        int hashCode2 = (hashCode ^ (pa0Var == null ? 0 : pa0Var.hashCode())) * 1000003;
        ta0 ta0Var = this.f;
        return hashCode2 ^ (ta0Var != null ? ta0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
