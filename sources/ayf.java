// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ayf extends a25 {
    public final /* synthetic */ kg2 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayf(kg2 kg2Var, kg2 kg2Var2) {
        super(kg2Var, 1.0f);
        this.H = kg2Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
