// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pw3 extends io {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ xw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pw3(xw3 xw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = xw3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        xw3 xw3Var = this.f0;
        switch (b) {
            case 0:
                xw3Var.invalidate();
                break;
            default:
                xw3Var.invalidate();
                break;
        }
    }
}
