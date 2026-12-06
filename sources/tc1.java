// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class tc1 extends zn {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ uc1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tc1(uc1 uc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = uc1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        uc1 uc1Var = this.f0;
        switch (b) {
            case 0:
                uc1Var.invalidateSelf();
                break;
            default:
                uc1Var.invalidateSelf();
                break;
        }
    }
}
