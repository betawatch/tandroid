// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bs3 implements sy2 {
    public final /* synthetic */ sy2 a;
    public final Throwable b;

    public bs3(sy2 sy2Var, Throwable th) {
        this.a = sy2Var;
        this.b = th;
    }

    @Override // sy2
    public final Object fold(Object obj, kt4 kt4Var) {
        return this.a.fold(obj, kt4Var);
    }

    @Override // sy2
    public final qy2 get(ry2 ry2Var) {
        return this.a.get(ry2Var);
    }

    @Override // sy2
    public final sy2 minusKey(ry2 ry2Var) {
        return this.a.minusKey(ry2Var);
    }

    @Override // sy2
    public final sy2 plus(sy2 sy2Var) {
        return this.a.plus(sy2Var);
    }
}
