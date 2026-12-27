// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ke1 extends hp {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ le1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ke1(le1 le1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = le1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        le1 le1Var = this.f0;
        switch (b) {
            case 0:
                le1Var.invalidateSelf();
                break;
            default:
                le1Var.invalidateSelf();
                break;
        }
    }
}
