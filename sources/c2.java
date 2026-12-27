// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class c2 implements a23 {
    public final b23 a;

    public c2(b23 b23Var) {
        this.a = b23Var;
    }

    @Override // c23
    public final Object fold(Object obj, k15 k15Var) {
        return k15Var.invoke(obj, this);
    }

    @Override // c23
    public a23 get(b23 b23Var) {
        return fmg.a(this, b23Var);
    }

    @Override // a23
    public final b23 getKey() {
        return this.a;
    }

    @Override // c23
    public c23 minusKey(b23 b23Var) {
        return fmg.b(this, b23Var);
    }

    @Override // c23
    public final c23 plus(c23 c23Var) {
        return fmg.c(this, c23Var);
    }
}
