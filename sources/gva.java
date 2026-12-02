// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class gva implements dy2, az2 {
    public final dy2 a;
    public final qy2 b;

    public gva(dy2 dy2Var, qy2 qy2Var) {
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
