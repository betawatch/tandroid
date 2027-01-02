// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ic1 extends wo {
    public final /* synthetic */ byte e0;
    public final /* synthetic */ jc1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ic1(jc1 jc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = jc1Var;
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        byte b = this.e0;
        jc1 jc1Var = this.f0;
        switch (b) {
            case 0:
                jc1Var.invalidateSelf();
                break;
            default:
                jc1Var.invalidateSelf();
                break;
        }
    }
}
