// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class l9b implements p13, m23 {
    public final p13 a;
    public final c23 b;

    public l9b(p13 p13Var, c23 c23Var) {
        this.a = p13Var;
        this.b = c23Var;
    }

    @Override // m23
    public final m23 getCallerFrame() {
        p13 p13Var = this.a;
        if (p13Var instanceof m23) {
            return (m23) p13Var;
        }
        return null;
    }

    @Override // p13
    public final c23 getContext() {
        return this.b;
    }

    @Override // p13
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
