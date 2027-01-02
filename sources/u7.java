// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class u7 extends wo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ y7 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u7(y7 y7Var, byte b) {
        super(false, true, true);
        this.e0 = b;
        this.f0 = y7Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        y7 y7Var = this.f0;
        switch (b) {
            case 0:
                y7Var.invalidate();
                break;
            default:
                y7Var.invalidate();
                break;
        }
    }
}
