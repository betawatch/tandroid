// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pa0 {
    public final Integer a;
    public final Object b;
    public final dp8 c;
    public final jb0 d;

    public pa0(Integer num, Object obj, dp8 dp8Var, jb0 jb0Var) {
        this.a = num;
        if (obj == null) {
            w3d.j("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = dp8Var;
        this.d = jb0Var;
    }

    public static pa0 a(Object obj) {
        return new pa0(null, obj, dp8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pa0)) {
            return false;
        }
        pa0 pa0Var = (pa0) obj;
        Integer num = pa0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(pa0Var.b) || !this.c.equals(pa0Var.c)) {
            return false;
        }
        jb0 jb0Var = pa0Var.d;
        jb0 jb0Var2 = this.d;
        return jb0Var2 == null ? jb0Var == null : jb0Var2.equals(jb0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        jb0 jb0Var = this.d;
        return (hashCode ^ (jb0Var != null ? jb0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
