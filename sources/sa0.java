// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class sa0 {
    public final Integer a;
    public final Object b;
    public final mt8 c;
    public final mb0 d;

    public sa0(Integer num, Object obj, mt8 mt8Var, mb0 mb0Var) {
        this.a = num;
        if (obj == null) {
            i8d.i("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = mt8Var;
        this.d = mb0Var;
    }

    public static sa0 a(Object obj) {
        return new sa0(null, obj, mt8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sa0)) {
            return false;
        }
        sa0 sa0Var = (sa0) obj;
        Integer num = sa0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(sa0Var.b) || !this.c.equals(sa0Var.c)) {
            return false;
        }
        mb0 mb0Var = sa0Var.d;
        mb0 mb0Var2 = this.d;
        return mb0Var2 == null ? mb0Var == null : mb0Var2.equals(mb0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        mb0 mb0Var = this.d;
        return (hashCode ^ (mb0Var != null ? mb0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
