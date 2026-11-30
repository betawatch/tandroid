// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class qrc extends sy4 {
    public final /* synthetic */ fl1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qrc(fl1 fl1Var, fl1 fl1Var2) {
        super(fl1Var, 1.0f);
        this.E = fl1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
