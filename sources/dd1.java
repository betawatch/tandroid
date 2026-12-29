// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dd1 extends uo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ ed1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dd1(ed1 ed1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = ed1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        ed1 ed1Var = this.f0;
        switch (b) {
            case 0:
                ed1Var.invalidateSelf();
                break;
            default:
                ed1Var.invalidateSelf();
                break;
        }
    }
}
