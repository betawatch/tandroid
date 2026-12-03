// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class nc1 extends tn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ oc1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nc1(oc1 oc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = oc1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        oc1 oc1Var = this.f0;
        switch (b) {
            case 0:
                oc1Var.invalidateSelf();
                break;
            default:
                oc1Var.invalidateSelf();
                break;
        }
    }
}
