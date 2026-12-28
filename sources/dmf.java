// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class dmf extends t45 {
    public final /* synthetic */ wh2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmf(wh2 wh2Var, wh2 wh2Var2) {
        super(wh2Var, 1.0f);
        this.H = wh2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
