// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class re1 extends jp {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ se1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ re1(se1 se1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = se1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        se1 se1Var = this.f0;
        switch (b) {
            case 0:
                se1Var.invalidateSelf();
                break;
            default:
                se1Var.invalidateSelf();
                break;
        }
    }
}
