// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class d2 implements hz2 {
    public final iz2 a;

    public d2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override // jz2
    public final Object fold(Object obj, zu4 zu4Var) {
        return zu4Var.invoke(obj, this);
    }

    @Override // jz2
    public hz2 get(iz2 iz2Var) {
        return jke.a(this, iz2Var);
    }

    @Override // hz2
    public final iz2 getKey() {
        return this.a;
    }

    @Override // jz2
    public jz2 minusKey(iz2 iz2Var) {
        return jke.b(this, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return jke.c(this, jz2Var);
    }
}
