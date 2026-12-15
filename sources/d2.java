// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class d2 implements b03 {
    public final c03 a;

    public d2(c03 c03Var) {
        this.a = c03Var;
    }

    @Override // d03
    public final Object fold(Object obj, hw4 hw4Var) {
        return hw4Var.invoke(obj, this);
    }

    @Override // d03
    public b03 get(c03 c03Var) {
        return zoe.a(this, c03Var);
    }

    @Override // b03
    public final c03 getKey() {
        return this.a;
    }

    @Override // d03
    public d03 minusKey(c03 c03Var) {
        return zoe.b(this, c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return zoe.c(this, d03Var);
    }
}
