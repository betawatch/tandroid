// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tsa implements ix2, fy2 {
    public final ix2 a;
    public final vx2 b;

    public tsa(ix2 ix2Var, vx2 vx2Var) {
        this.a = ix2Var;
        this.b = vx2Var;
    }

    @Override // fy2
    public final fy2 getCallerFrame() {
        ix2 ix2Var = this.a;
        if (ix2Var instanceof fy2) {
            return (fy2) ix2Var;
        }
        return null;
    }

    @Override // ix2
    public final vx2 getContext() {
        return this.b;
    }

    @Override // ix2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
