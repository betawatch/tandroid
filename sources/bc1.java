// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bc1 extends gn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ cc1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bc1(cc1 cc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = cc1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        cc1 cc1Var = this.f0;
        switch (b) {
            case 0:
                cc1Var.invalidateSelf();
                break;
            default:
                cc1Var.invalidateSelf();
                break;
        }
    }
}
