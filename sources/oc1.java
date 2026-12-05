// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
