// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class an9 extends yg0 implements rw4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public an9(int i, qz2 qz2Var) {
        super(qz2Var);
        if (qz2Var == null || qz2Var.getContext() == v54.a) {
            this.a = i;
        } else {
            hi6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // rw4
    public final int getArity() {
        return this.a;
    }

    @Override // qz2
    public final d03 getContext() {
        return v54.a;
    }

    @Override // yg0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        sh9.a.getClass();
        return th9.a(this);
    }
}
