// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mb0 {
    public final Integer a;
    public final Object b;
    public final xr8 c;
    public final gc0 d;

    public mb0(Integer num, Object obj, xr8 xr8Var, gc0 gc0Var) {
        this.a = num;
        if (obj == null) {
            scg.i("Null payload");
            throw null;
        }
        this.b = obj;
        this.c = xr8Var;
        this.d = gc0Var;
    }

    public static mb0 a(Object obj) {
        return new mb0(null, obj, xr8.a, null);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mb0)) {
            return false;
        }
        mb0 mb0Var = (mb0) obj;
        Integer num = mb0Var.a;
        Integer num2 = this.a;
        if (num2 == null) {
            if (num != null) {
                return false;
            }
        } else if (!num2.equals(num)) {
            return false;
        }
        if (!this.b.equals(mb0Var.b) || !this.c.equals(mb0Var.c)) {
            return false;
        }
        gc0 gc0Var = mb0Var.d;
        gc0 gc0Var2 = this.d;
        return gc0Var2 == null ? gc0Var == null : gc0Var2.equals(gc0Var);
    }

    public final int hashCode() {
        Integer num = this.a;
        int hashCode = ((((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        gc0 gc0Var = this.d;
        return (hashCode ^ (gc0Var != null ? gc0Var.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=null}";
    }
}
