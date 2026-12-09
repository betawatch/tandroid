// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bw3 extends ho {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ jw3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bw3(jw3 jw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = jw3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        jw3 jw3Var = this.f0;
        switch (b) {
            case 0:
                jw3Var.invalidate();
                break;
            default:
                jw3Var.invalidate();
                break;
        }
    }
}
