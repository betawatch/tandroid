// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class e04 extends hp {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ n04 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e04(n04 n04Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = n04Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        n04 n04Var = this.f0;
        switch (b) {
            case 0:
                n04Var.invalidate();
                break;
            default:
                n04Var.invalidate();
                break;
        }
    }
}
