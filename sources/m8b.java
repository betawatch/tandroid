// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class m8b implements o13, l23 {
    public final o13 a;
    public final b23 b;

    public m8b(o13 o13Var, b23 b23Var) {
        this.a = o13Var;
        this.b = b23Var;
    }

    @Override // l23
    public final l23 getCallerFrame() {
        o13 o13Var = this.a;
        if (o13Var instanceof l23) {
            return (l23) o13Var;
        }
        return null;
    }

    @Override // o13
    public final b23 getContext() {
        return this.b;
    }

    @Override // o13
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
