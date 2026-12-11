// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class hxc extends x25 {
    public final /* synthetic */ mm1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hxc(mm1 mm1Var, mm1 mm1Var2) {
        super(mm1Var, 1.0f);
        this.E = mm1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
