// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class d2 implements tx2 {
    public final ux2 a;

    public d2(ux2 ux2Var) {
        this.a = ux2Var;
    }

    @Override // vx2
    public final Object fold(Object obj, ft4 ft4Var) {
        return ft4Var.invoke(obj, this);
    }

    @Override // vx2
    public tx2 get(ux2 ux2Var) {
        return x1e.a(this, ux2Var);
    }

    @Override // tx2
    public final ux2 getKey() {
        return this.a;
    }

    @Override // vx2
    public vx2 minusKey(ux2 ux2Var) {
        return x1e.b(this, ux2Var);
    }

    @Override // vx2
    public final vx2 plus(vx2 vx2Var) {
        return x1e.c(this, vx2Var);
    }
}
