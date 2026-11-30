// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class du3 extends hn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ lu3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ du3(lu3 lu3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = lu3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        lu3 lu3Var = this.f0;
        switch (b) {
            case 0:
                lu3Var.invalidate();
                break;
            default:
                lu3Var.invalidate();
                break;
        }
    }
}
