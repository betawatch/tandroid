// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cd1 extends uo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ dd1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cd1(dd1 dd1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = dd1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        dd1 dd1Var = this.f0;
        switch (b) {
            case 0:
                dd1Var.invalidateSelf();
                break;
            default:
                dd1Var.invalidateSelf();
                break;
        }
    }
}
