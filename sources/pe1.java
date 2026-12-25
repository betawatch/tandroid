// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pe1 extends jp {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ qe1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pe1(qe1 qe1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = qe1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        qe1 qe1Var = this.f0;
        switch (b) {
            case 0:
                qe1Var.invalidateSelf();
                break;
            default:
                qe1Var.invalidateSelf();
                break;
        }
    }
}
