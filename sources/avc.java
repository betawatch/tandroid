// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class avc extends e15 {
    public final /* synthetic */ em1 E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avc(em1 em1Var, em1 em1Var2) {
        super(em1Var, 1.0f);
        this.E = em1Var2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
