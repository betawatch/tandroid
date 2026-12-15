// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class b0b implements qz2, n03 {
    public final qz2 a;
    public final d03 b;

    public b0b(qz2 qz2Var, d03 d03Var) {
        this.a = qz2Var;
        this.b = d03Var;
    }

    @Override // n03
    public final n03 getCallerFrame() {
        qz2 qz2Var = this.a;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }

    @Override // qz2
    public final d03 getContext() {
        return this.b;
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
