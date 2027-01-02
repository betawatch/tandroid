// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pa0 extends fz2 {
    public final long a;
    public final String b;
    public final ra0 c;
    public final bb0 d;
    public final cb0 e;
    public final gb0 f;

    public pa0(long j, String str, ra0 ra0Var, bb0 bb0Var, cb0 cb0Var, gb0 gb0Var) {
        this.a = j;
        this.b = str;
        this.c = ra0Var;
        this.d = bb0Var;
        this.e = cb0Var;
        this.f = gb0Var;
    }

    public final oa0 a() {
        oa0 oa0Var = new oa0();
        oa0Var.b = this.a;
        oa0Var.c = this.b;
        oa0Var.d = this.c;
        oa0Var.e = this.d;
        oa0Var.f = this.e;
        oa0Var.g = this.f;
        oa0Var.a = (byte) 1;
        return oa0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fz2)) {
            return false;
        }
        pa0 pa0Var = (pa0) ((fz2) obj);
        if (this.a != pa0Var.a || !this.b.equals(pa0Var.b) || !this.c.equals(pa0Var.c) || !this.d.equals(pa0Var.d)) {
            return false;
        }
        cb0 cb0Var = pa0Var.e;
        cb0 cb0Var2 = this.e;
        if (cb0Var2 == null) {
            if (cb0Var != null) {
                return false;
            }
        } else if (!cb0Var2.equals(cb0Var)) {
            return false;
        }
        gb0 gb0Var = pa0Var.f;
        gb0 gb0Var2 = this.f;
        return gb0Var2 == null ? gb0Var == null : gb0Var2.equals(gb0Var);
    }

    public final int hashCode() {
        long j = this.a;
        int hashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        cb0 cb0Var = this.e;
        int hashCode2 = (hashCode ^ (cb0Var == null ? 0 : cb0Var.hashCode())) * 1000003;
        gb0 gb0Var = this.f;
        return hashCode2 ^ (gb0Var != null ? gb0Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
