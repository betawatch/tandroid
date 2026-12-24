// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s9b implements x13, u23 {
    public final x13 a;
    public final k23 b;

    public s9b(x13 x13Var, k23 k23Var) {
        this.a = x13Var;
        this.b = k23Var;
    }

    @Override // u23
    public final u23 getCallerFrame() {
        x13 x13Var = this.a;
        if (x13Var instanceof u23) {
            return (u23) x13Var;
        }
        return null;
    }

    @Override // x13
    public final k23 getContext() {
        return this.b;
    }

    @Override // x13
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
