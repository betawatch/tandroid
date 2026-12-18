// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class bu9 extends jh0 implements v05 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public bu9(int i, v03 v03Var) {
        super(v03Var);
        if (v03Var == null || v03Var.getContext() == o84.a) {
            this.a = i;
        } else {
            nn6.k("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // v05
    public final int getArity() {
        return this.a;
    }

    @Override // v03
    public final i13 getContext() {
        return o84.a;
    }

    @Override // jh0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        po9.a.getClass();
        return qo9.a(this);
    }
}
