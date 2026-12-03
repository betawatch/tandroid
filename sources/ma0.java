// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ma0 {
    public final Integer a;
    public final Object b;
    public final wr8 c;
    public final gb0 d;

    public ma0(Integer num, Object obj, wr8 wr8Var, gb0 gb0Var) {
        this.a = num;
        if (obj == null) {
            h7d.j("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = wr8Var;
        this.d = gb0Var;
    }

    public static ma0 a(Object obj) {
        return new ma0(null, obj, wr8.a, null);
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
