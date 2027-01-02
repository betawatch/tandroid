// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class fu3 extends wo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ ou3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu3(ou3 ou3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = ou3Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        ou3 ou3Var = this.f0;
        switch (b) {
            case 0:
                ou3Var.invalidate();
                break;
            default:
                ou3Var.invalidate();
                break;
        }
    }
}
