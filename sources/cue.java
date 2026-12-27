// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class cue extends t85 {
    public final /* synthetic */ ik2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cue(ik2 ik2Var, ik2 ik2Var2) {
        super(ik2Var, 1.0f);
        this.H = ik2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
