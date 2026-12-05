// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t7 extends un {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ x7 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t7(x7 x7Var, byte b) {
        super(false, true, true);
        this.e0 = b;
        this.f0 = x7Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        x7 x7Var = this.f0;
        switch (b) {
            case 0:
                x7Var.invalidate();
                break;
            default:
                x7Var.invalidate();
                break;
        }
    }
}
