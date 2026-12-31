// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oc1 extends wo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ pc1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oc1(pc1 pc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = pc1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        pc1 pc1Var = this.f0;
        switch (b) {
            case 0:
                pc1Var.invalidateSelf();
                break;
            default:
                pc1Var.invalidateSelf();
                break;
        }
    }
}
