// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nw3 extends io {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ vw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nw3(vw3 vw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = vw3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        vw3 vw3Var = this.f0;
        switch (b) {
            case 0:
                vw3Var.invalidate();
                break;
            default:
                vw3Var.invalidate();
                break;
        }
    }
}
