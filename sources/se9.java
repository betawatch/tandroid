// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class se9 extends hh0 implements lt4 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public se9(int i, iw2 iw2Var) {
        super(iw2Var);
        if (iw2Var == null || iw2Var.getContext() == j24.a) {
            this.a = i;
        } else {
            ld6.l("Coroutines with restricted suspension must have EmptyCoroutineContext");
            throw null;
        }
    }

    @Override // lt4
    public final int getArity() {
        return this.a;
    }

    @Override // iw2
    public final uw2 getContext() {
        return j24.a;
    }

    @Override // hh0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        m99.a.getClass();
        return n99.a(this);
    }
}
