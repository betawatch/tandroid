// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
