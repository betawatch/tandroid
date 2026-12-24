// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rw3 extends io {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ zw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rw3(zw3 zw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = zw3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        zw3 zw3Var = this.f0;
        switch (b) {
            case 0:
                zw3Var.invalidate();
                break;
            default:
                zw3Var.invalidate();
                break;
        }
    }
}
