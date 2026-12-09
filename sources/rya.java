// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rya implements gz2, d03 {
    public final gz2 a;
    public final tz2 b;

    public rya(gz2 gz2Var, tz2 tz2Var) {
        this.a = gz2Var;
        this.b = tz2Var;
    }

    @Override // d03
    public final d03 getCallerFrame() {
        gz2 gz2Var = this.a;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }

    @Override // gz2
    public final tz2 getContext() {
        return this.b;
    }

    @Override // gz2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
