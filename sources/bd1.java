// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
