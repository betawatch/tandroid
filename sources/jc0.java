// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class jc0 {
    public final Integer a;
    public final Object b;
    public final v29 c;
    public final dd0 d;

    public jc0(Integer num, Object obj, v29 v29Var, dd0 dd0Var) {
        this.a = num;
        if (obj == null) {
            pod.j("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = v29Var;
        this.d = dd0Var;
    }

    public static jc0 a(Object obj) {
        return new jc0(null, obj, v29.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jc0)) {
            return false;
        }
        jc0 jc0Var = (jc0) obj;
        Integer num = jc0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(jc0Var.b) || !this.c.equals(jc0Var.c)) {
            return false;
        }
        dd0 dd0Var = jc0Var.d;
        dd0 dd0Var2 = this.d;
        return dd0Var2 == null ? dd0Var == null : dd0Var2.equals(dd0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        dd0 dd0Var = this.d;
        return (hashCode ^ (dd0Var != null ? dd0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
