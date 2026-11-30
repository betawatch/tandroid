// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class pg9 extends qf0 implements pt4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public pg9(int i, ix2 ix2Var) {
        super(ix2Var);
        if (ix2Var == null || ix2Var.getContext() == d34.a) {
            this.a = i;
        } else {
            kr5.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // pt4
    public final int getArity() {
        return this.a;
    }

    @Override // ix2
    public final vx2 getContext() {
        return d34.a;
    }

    @Override // qf0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ab9.a.getClass();
        return bb9.a(this);
    }
}
