// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class fuc extends j05 {
    public final /* synthetic */ rl1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fuc(rl1 rl1Var, rl1 rl1Var2) {
        super(rl1Var, 1.0f);
        this.E = rl1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
