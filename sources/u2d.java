// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class u2d extends x35 {
    public final /* synthetic */ li2 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u2d(li2 li2Var, li2 li2Var2) {
        super(li2Var, 1.0f);
        this.E = li2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
