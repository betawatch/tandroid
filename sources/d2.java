// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class d2 implements b03 {
    public final c03 a;

    public d2(c03 c03Var) {
        this.a = c03Var;
    }

    @Override // d03
    public final Object fold(Object obj, gw4 gw4Var) {
        return gw4Var.invoke(obj, this);
    }

    @Override // d03
    public b03 get(c03 c03Var) {
        return xoe.a(this, c03Var);
    }

    @Override // b03
    public final c03 getKey() {
        return this.a;
    }

    @Override // d03
    public d03 minusKey(c03 c03Var) {
        return xoe.b(this, c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return xoe.c(this, d03Var);
    }
}
