// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hc0 {
    public final Integer a;
    public final Object b;
    public final q39 c;
    public final bd0 d;

    public hc0(Integer num, Object obj, q39 q39Var, bd0 bd0Var) {
        this.a = num;
        if (obj == null) {
            yaf.i("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = q39Var;
        this.d = bd0Var;
    }

    public static hc0 a(Object obj) {
        return new hc0(null, obj, q39.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hc0)) {
            return false;
        }
        hc0 hc0Var = (hc0) obj;
        Integer num = hc0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(hc0Var.b) || !this.c.equals(hc0Var.c)) {
            return false;
        }
        bd0 bd0Var = hc0Var.d;
        bd0 bd0Var2 = this.d;
        return bd0Var2 == null ? bd0Var == null : bd0Var2.equals(bd0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        bd0 bd0Var = this.d;
        return (hashCode ^ (bd0Var != null ? bd0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
