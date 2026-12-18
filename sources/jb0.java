// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jb0 {
    public final Integer a;
    public final Object b;
    public final i29 c;
    public final dc0 d;

    public jb0(Integer num, Object obj, i29 i29Var, dc0 dc0Var) {
        this.a = num;
        if (obj == null) {
            ild.c("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = i29Var;
        this.d = dc0Var;
    }

    public static jb0 a(Object obj) {
        return new jb0(null, obj, i29.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jb0)) {
            return false;
        }
        jb0 jb0Var = (jb0) obj;
        Integer num = jb0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(jb0Var.b) || !this.c.equals(jb0Var.c)) {
            return false;
        }
        dc0 dc0Var = jb0Var.d;
        dc0 dc0Var2 = this.d;
        return dc0Var2 == null ? dc0Var == null : dc0Var2.equals(dc0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        dc0 dc0Var = this.d;
        return (hashCode ^ (dc0Var != null ? dc0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
