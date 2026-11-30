// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class bua implements kx2, hy2 {
    public final kx2 a;
    public final xx2 b;

    public bua(kx2 kx2Var, xx2 xx2Var) {
        this.a = kx2Var;
        this.b = xx2Var;
    }

    @Override // hy2
    public final hy2 getCallerFrame() {
        kx2 kx2Var = this.a;
        if (kx2Var instanceof hy2) {
            return (hy2) kx2Var;
        }
        return null;
    }

    @Override // kx2
    public final xx2 getContext() {
        return this.b;
    }

    @Override // kx2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
