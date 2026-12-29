// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class c2 implements hz2 {
    public final iz2 a;

    public c2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override // jz2
    public final Object fold(Object obj, lx4 lx4Var) {
        return lx4Var.invoke(obj, this);
    }

    @Override // jz2
    public hz2 get(iz2 iz2Var) {
        return ghh.a(this, iz2Var);
    }

    @Override // hz2
    public final iz2 getKey() {
        return this.a;
    }

    @Override // jz2
    public jz2 minusKey(iz2 iz2Var) {
        return ghh.b(this, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return ghh.c(this, jz2Var);
    }
}
