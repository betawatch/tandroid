// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oc1 extends un {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ pc1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oc1(pc1 pc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = pc1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        pc1 pc1Var = this.f0;
        switch (b) {
            case 0:
                pc1Var.invalidateSelf();
                break;
            default:
                pc1Var.invalidateSelf();
                break;
        }
    }
}
