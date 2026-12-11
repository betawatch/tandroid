// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class tl9 extends yg0 implements bw4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public tl9(int i, dz2 dz2Var) {
        super(dz2Var);
        if (dz2Var == null || dz2Var.getContext() == e54.a) {
            this.a = i;
        } else {
            ih6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // bw4
    public final int getArity() {
        return this.a;
    }

    @Override // dz2
    public final qz2 getContext() {
        return e54.a;
    }

    @Override // yg0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        mg9.a.getClass();
        return ng9.a(this);
    }
}
