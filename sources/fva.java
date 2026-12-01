// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class fva implements dy2, az2 {
    public final dy2 a;
    public final qy2 b;

    public fva(dy2 dy2Var, qy2 qy2Var) {
        this.a = dy2Var;
        this.b = qy2Var;
    }

    @Override // az2
    public final az2 getCallerFrame() {
        dy2 dy2Var = this.a;
        if (dy2Var instanceof az2) {
            return (az2) dy2Var;
        }
        return null;
    }

    @Override // dy2
    public final qy2 getContext() {
        return this.b;
    }

    @Override // dy2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
