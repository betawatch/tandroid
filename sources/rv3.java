// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
