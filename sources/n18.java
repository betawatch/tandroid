// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class n18 implements ix2 {
    public final /* synthetic */ rn1 a;

    public n18(rn1 rn1Var) {
        this.a = rn1Var;
    }

    @Override // ix2
    public final vx2 getContext() {
        return d34.a;
    }

    @Override // ix2
    public final void resumeWith(Object obj) {
        boolean z = obj instanceof qg9;
        rn1 rn1Var = this.a;
        if (z) {
            rn1Var.a(null, ((qg9) obj).a);
        } else {
            rn1Var.a(obj, null);
        }
    }
}
