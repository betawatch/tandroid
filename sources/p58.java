// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class p58 implements hx2 {
    public final /* synthetic */ jo1 a;

    public p58(jo1 jo1Var) {
        this.a = jo1Var;
    }

    @Override // hx2
    public final ux2 getContext() {
        return c44.a;
    }

    @Override // hx2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof oi9;
        jo1 jo1Var = this.a;
        if (z) {
            jo1Var.a(null, ((oi9) obj).a);
        } else {
            jo1Var.a(obj, null);
        }
    }
}
