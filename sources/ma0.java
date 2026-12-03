// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ma0 {
    public final Integer a;
    public final Object b;
    public final vr8 c;
    public final gb0 d;

    public ma0(Integer num, Object obj, vr8 vr8Var, gb0 gb0Var) {
        this.a = num;
        if (obj == null) {
            g7d.j("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = vr8Var;
        this.d = gb0Var;
    }

    public static ma0 a(Object obj) {
        return new ma0(null, obj, vr8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ma0)) {
            return false;
        }
        ma0 ma0Var = (ma0) obj;
        Integer num = ma0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(ma0Var.b) || !this.c.equals(ma0Var.c)) {
            return false;
        }
        gb0 gb0Var = ma0Var.d;
        gb0 gb0Var2 = this.d;
        return gb0Var2 == null ? gb0Var == null : gb0Var2.equals(gb0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        gb0 gb0Var = this.d;
        return (hashCode ^ (gb0Var != null ? gb0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
