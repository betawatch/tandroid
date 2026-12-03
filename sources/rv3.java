// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class rv3 extends tn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ zv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rv3(zv3 zv3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = zv3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        zv3 zv3Var = this.f0;
        switch (b) {
            case 0:
                zv3Var.invalidate();
                break;
            default:
                zv3Var.invalidate();
                break;
        }
    }
}
