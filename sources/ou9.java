// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class ou9 extends hi0 implements t15 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public ou9(int i, o13 o13Var) {
        super(o13Var);
        if (o13Var == null || o13Var.getContext() == o94.a) {
            this.a = i;
        } else {
            no6.j("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // t15
    public final int getArity() {
        return this.a;
    }

    @Override // o13
    public final b23 getContext() {
        return o94.a;
    }

    @Override // hi0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        dp9.a.getClass();
        return ep9.a(this);
    }
}
