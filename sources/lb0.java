// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class lb0 {
    public final Integer a;
    public final Object b;
    public final uo8 c;
    public final fc0 d;

    public lb0(Integer num, Object obj, uo8 uo8Var, fc0 fc0Var) {
        this.a = num;
        if (obj == null) {
            tag.j("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = uo8Var;
        this.d = fc0Var;
    }

    public static lb0 a(Object obj) {
        return new lb0(null, obj, uo8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof lb0)) {
            return false;
        }
        lb0 lb0Var = (lb0) obj;
        Integer num = lb0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(lb0Var.b) || !this.c.equals(lb0Var.c)) {
            return false;
        }
        fc0 fc0Var = lb0Var.d;
        fc0 fc0Var2 = this.d;
        return fc0Var2 == null ? fc0Var == null : fc0Var2.equals(fc0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        fc0 fc0Var = this.d;
        return (hashCode ^ (fc0Var != null ? fc0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
