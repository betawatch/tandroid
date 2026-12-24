// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class rx3 implements k23 {
    public final /* synthetic */ k23 a;
    public final Throwable b;

    public rx3(k23 k23Var, Throwable th) {
        this.a = k23Var;
        this.b = th;
    }

    @Override // k23
    public final Object fold(Object obj, q15 q15Var) {
        return this.a.fold(obj, q15Var);
    }

    @Override // k23
    public final i23 get(j23 j23Var) {
        return this.a.get(j23Var);
    }

    @Override // k23
    public final k23 minusKey(j23 j23Var) {
        return this.a.minusKey(j23Var);
    }

    @Override // k23
    public final k23 plus(k23 k23Var) {
        return this.a.plus(k23Var);
    }
}
