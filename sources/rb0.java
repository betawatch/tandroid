// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class rb0 {
    public final Integer a;
    public final Object b;
    public final ww8 c;
    public final lc0 d;

    public rb0(Integer num, Object obj, ww8 ww8Var, lc0 lc0Var) {
        this.a = num;
        if (obj == null) {
            i3g.j("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = ww8Var;
        this.d = lc0Var;
    }

    public static rb0 a(Object obj) {
        return new rb0(null, obj, ww8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rb0)) {
            return false;
        }
        rb0 rb0Var = (rb0) obj;
        Integer num = rb0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(rb0Var.b) || !this.c.equals(rb0Var.c)) {
            return false;
        }
        lc0 lc0Var = rb0Var.d;
        lc0 lc0Var2 = this.d;
        return lc0Var2 == null ? lc0Var == null : lc0Var2.equals(lc0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        lc0 lc0Var = this.d;
        return (hashCode ^ (lc0Var != null ? lc0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
