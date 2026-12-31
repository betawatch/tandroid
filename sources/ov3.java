// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ov3 extends wo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ xv3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ov3(xv3 xv3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = xv3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        xv3 xv3Var = this.f0;
        switch (b) {
            case 0:
                xv3Var.invalidate();
                break;
            default:
                xv3Var.invalidate();
                break;
        }
    }
}
