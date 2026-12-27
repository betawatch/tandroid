// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class c2 implements z13 {
    public final a23 a;

    public c2(a23 a23Var) {
        this.a = a23Var;
    }

    @Override // b23
    public final Object fold(Object obj, j15 j15Var) {
        return j15Var.invoke(obj, this);
    }

    @Override // b23
    public z13 get(a23 a23Var) {
        return wkg.a(this, a23Var);
    }

    @Override // z13
    public final a23 getKey() {
        return this.a;
    }

    @Override // b23
    public b23 minusKey(a23 a23Var) {
        return wkg.b(this, a23Var);
    }

    @Override // b23
    public final b23 plus(b23 b23Var) {
        return wkg.c(this, b23Var);
    }
}
