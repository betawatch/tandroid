// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
