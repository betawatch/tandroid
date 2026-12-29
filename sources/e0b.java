// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e0b implements wy2, tz2 {
    public final wy2 a;
    public final jz2 b;

    public e0b(wy2 wy2Var, jz2 jz2Var) {
        this.a = wy2Var;
        this.b = jz2Var;
    }

    @Override // tz2
    public final tz2 getCallerFrame() {
        wy2 wy2Var = this.a;
        if (wy2Var instanceof tz2) {
            return (tz2) wy2Var;
        }
        return null;
    }

    @Override // wy2
    public final jz2 getContext() {
        return this.b;
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
