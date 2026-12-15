// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class qw3 extends io {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ yw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qw3(yw3 yw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = yw3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        yw3 yw3Var = this.f0;
        switch (b) {
            case 0:
                yw3Var.invalidate();
                break;
            default:
                yw3Var.invalidate();
                break;
        }
    }
}
