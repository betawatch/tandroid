// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mta implements hx2, ey2 {
    public final hx2 a;
    public final ux2 b;

    public mta(hx2 hx2Var, ux2 ux2Var) {
        this.a = hx2Var;
        this.b = ux2Var;
    }

    @Override // ey2
    public final ey2 getCallerFrame() {
        hx2 hx2Var = this.a;
        if (hx2Var instanceof ey2) {
            return (ey2) hx2Var;
        }
        return null;
    }

    @Override // hx2
    public final ux2 getContext() {
        return this.b;
    }

    @Override // hx2
    public final void resumeWith(Object obj) {
        this.a.resumeWith(obj);
    }
}
