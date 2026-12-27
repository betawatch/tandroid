// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class nv9 extends hi0 implements u15 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public nv9(int i, p13 p13Var) {
        super(p13Var);
        if (p13Var == null || p13Var.getContext() == p94.a) {
            this.a = i;
        } else {
            po6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // u15
    public final int getArity() {
        return this.a;
    }

    @Override // p13
    public final c23 getContext() {
        return p94.a;
    }

    @Override // hi0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        cq9.a.getClass();
        return dq9.a(this);
    }
}
