// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class u28 implements kx2 {
    public final /* synthetic */ rn1 a;

    public u28(rn1 rn1Var) {
        this.a = rn1Var;
    }

    @Override // kx2
    public final xx2 getContext() {
        return g34.a;
    }

    @Override // kx2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof xh9;
        rn1 rn1Var = this.a;
        if (z) {
            rn1Var.a(null, ((xh9) obj).a);
        } else {
            rn1Var.a(obj, null);
        }
    }
}
