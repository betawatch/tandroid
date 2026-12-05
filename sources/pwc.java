// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class pwc extends n15 {
    public final /* synthetic */ em1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pwc(em1 em1Var, em1 em1Var2) {
        super(em1Var, 1.0f);
        this.E = em1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
