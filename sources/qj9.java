// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class qj9 extends og0 implements lv4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public qj9(int i, xy2 xy2Var) {
        super(xy2Var);
        if (xy2Var == null || xy2Var.getContext() == y44.a) {
            this.a = i;
        } else {
            pf6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // lv4
    public final int getArity() {
        return this.a;
    }

    @Override // xy2
    public final kz2 getContext() {
        return y44.a;
    }

    @Override // og0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ce9.a.getClass();
        return de9.a(this);
    }
}
