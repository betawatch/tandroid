// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class qj9 extends ng0 implements kv4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public qj9(int i, wy2 wy2Var) {
        super(wy2Var);
        if (wy2Var == null || wy2Var.getContext() == x44.a) {
            this.a = i;
        } else {
            of6.i("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // kv4
    public final int getArity() {
        return this.a;
    }

    @Override // wy2
    public final jz2 getContext() {
        return x44.a;
    }

    @Override // ng0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        ce9.a.getClass();
        return de9.a(this);
    }
}
