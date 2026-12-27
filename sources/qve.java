// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qve extends u85 {
    public final /* synthetic */ jk2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qve(jk2 jk2Var, jk2 jk2Var2) {
        super(jk2Var, 1.0f);
        this.H = jk2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
