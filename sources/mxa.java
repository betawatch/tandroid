// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mxa implements wy2, tz2 {
    public final wy2 a;
    public final jz2 b;

    public mxa(wy2 wy2Var, jz2 jz2Var) {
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
