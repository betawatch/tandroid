// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class lzc extends n35 {
    public final /* synthetic */ li2 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lzc(li2 li2Var, li2 li2Var2) {
        super(li2Var, 1.0f);
        this.E = li2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
