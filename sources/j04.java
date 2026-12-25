// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class j04 extends jp {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ r04 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j04(r04 r04Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = r04Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        r04 r04Var = this.f0;
        switch (b) {
            case 0:
                r04Var.invalidate();
                break;
            default:
                r04Var.invalidate();
                break;
        }
    }
}
