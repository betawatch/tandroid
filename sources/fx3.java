// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fx3 extends uo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ ox3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx3(ox3 ox3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = ox3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        ox3 ox3Var = this.f0;
        switch (b) {
            case 0:
                ox3Var.invalidate();
                break;
            default:
                ox3Var.invalidate();
                break;
        }
    }
}
