// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class tt3 implements d03 {
    public final /* synthetic */ d03 a;
    public final Throwable b;

    public tt3(d03 d03Var, Throwable th) {
        this.a = d03Var;
        this.b = th;
    }

    @Override // d03
    public final Object fold(Object obj, gw4 gw4Var) {
        return this.a.fold(obj, gw4Var);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        return this.a.get(c03Var);
    }

    @Override // d03
    public final d03 minusKey(c03 c03Var) {
        return this.a.minusKey(c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return this.a.plus(d03Var);
    }
}
