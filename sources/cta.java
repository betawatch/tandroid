// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class cta implements fy2, cz2 {
    public final fy2 a;
    public final sy2 b;

    public cta(fy2 fy2Var, sy2 sy2Var) {
        this.a = fy2Var;
        this.b = sy2Var;
    }

    @Override // cz2
    public final cz2 getCallerFrame() {
        fy2 fy2Var = this.a;
        if (fy2Var instanceof cz2) {
            return (cz2) fy2Var;
        }
        return null;
    }

    @Override // fy2
    public final sy2 getContext() {
        return this.b;
    }

    @Override // fy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
