// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class d2 implements hz2 {
    public final iz2 a;

    public d2(iz2 iz2Var) {
        this.a = iz2Var;
    }

    @Override // jz2
    public final Object fold(Object obj, jv4 jv4Var) {
        return jv4Var.invoke(obj, this);
    }

    @Override // jz2
    public hz2 get(iz2 iz2Var) {
        return yle.a(this, iz2Var);
    }

    @Override // hz2
    public final iz2 getKey() {
        return this.a;
    }

    @Override // jz2
    public jz2 minusKey(iz2 iz2Var) {
        return yle.b(this, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return yle.c(this, jz2Var);
    }
}
