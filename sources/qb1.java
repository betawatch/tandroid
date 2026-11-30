// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qb1 extends hn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ rb1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qb1(rb1 rb1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = rb1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        rb1 rb1Var = this.f0;
        switch (b) {
            case 0:
                rb1Var.invalidateSelf();
                break;
            default:
                rb1Var.invalidateSelf();
                break;
        }
    }
}
