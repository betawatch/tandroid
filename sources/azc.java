// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class azc extends k35 {
    public final /* synthetic */ li2 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public azc(li2 li2Var, li2 li2Var2) {
        super(li2Var, 1.0f);
        this.E = li2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
