// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class asc extends oz4 {
    public final /* synthetic */ dm1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asc(dm1 dm1Var, dm1 dm1Var2) {
        super(dm1Var, 1.0f);
        this.E = dm1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
