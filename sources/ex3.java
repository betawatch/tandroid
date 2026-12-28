// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ex3 extends uo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ nx3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ex3(nx3 nx3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = nx3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        nx3 nx3Var = this.f0;
        switch (b) {
            case 0:
                nx3Var.invalidate();
                break;
            default:
                nx3Var.invalidate();
                break;
        }
    }
}
