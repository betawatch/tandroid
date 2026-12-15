// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bd1 extends io {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ cd1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bd1(cd1 cd1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = cd1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        cd1 cd1Var = this.f0;
        switch (b) {
            case 0:
                cd1Var.invalidateSelf();
                break;
            default:
                cd1Var.invalidateSelf();
                break;
        }
    }
}
