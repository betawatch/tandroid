// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class qxc extends x25 {
    public final /* synthetic */ pm1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qxc(pm1 pm1Var, pm1 pm1Var2) {
        super(pm1Var, 1.0f);
        this.E = pm1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
