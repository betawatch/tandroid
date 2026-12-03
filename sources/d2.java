// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class d2 implements hz2 {
    public final iz2 a;

    public d2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override // jz2
    public final Object fold(Object obj, av4 av4Var) {
        return av4Var.invoke(obj, this);
    }

    @Override // jz2
    public hz2 get(iz2 iz2Var) {
        return kke.a(this, iz2Var);
    }

    @Override // hz2
    public final iz2 getKey() {
        return this.a;
    }

    @Override // jz2
    public jz2 minusKey(iz2 iz2Var) {
        return kke.b(this, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return kke.c(this, jz2Var);
    }
}
