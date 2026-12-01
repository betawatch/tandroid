// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class duc extends k05 {
    public final /* synthetic */ rl1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public duc(rl1 rl1Var, rl1 rl1Var2) {
        super(rl1Var, 1.0f);
        this.E = rl1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
