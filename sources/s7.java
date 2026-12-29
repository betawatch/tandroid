// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class s7 extends uo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ w7 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s7(w7 w7Var, byte b) {
        super(false, true, true);
        this.e0 = b;
        this.f0 = w7Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        w7 w7Var = this.f0;
        switch (b) {
            case 0:
                w7Var.invalidate();
                break;
            default:
                w7Var.invalidate();
                break;
        }
    }
}
