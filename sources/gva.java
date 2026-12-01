// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
