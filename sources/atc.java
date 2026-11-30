// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class atc extends nz4 {
    public final /* synthetic */ fl1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public atc(fl1 fl1Var, fl1 fl1Var2) {
        super(fl1Var, 1.0f);
        this.E = fl1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
