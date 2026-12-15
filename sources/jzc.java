// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class jzc extends m35 {
    public final /* synthetic */ li2 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jzc(li2 li2Var, li2 li2Var2) {
        super(li2Var, 1.0f);
        this.E = li2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
