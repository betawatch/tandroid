// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class d2 implements b03 {
    public final c03 a;

    public d2(c03 c03Var) {
        this.a = c03Var;
    }

    @Override // d03
    public final Object fold(Object obj, ew4 ew4Var) {
        return ew4Var.invoke(obj, this);
    }

    @Override // d03
    public b03 get(c03 c03Var) {
        return noe.a(this, c03Var);
    }

    @Override // b03
    public final c03 getKey() {
        return this.a;
    }

    @Override // d03
    public d03 minusKey(c03 c03Var) {
        return noe.b(this, c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return noe.c(this, d03Var);
    }
}
