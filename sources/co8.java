// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class co8 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fo8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public co8(fo8 fo8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = fo8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = fo8Var;
                break;
        }
    }

    @Override // tp
    public final void c(Object obj, float f) {
        byte b = this.b;
        fo8 fo8Var = this.c;
        switch (b) {
            case 0:
                fo8Var.r = f;
                ((fo8) obj).invalidate();
                break;
            default:
                fo8Var.n = f;
                ((fo8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        fo8 fo8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(fo8Var.r);
            default:
                return Float.valueOf(fo8Var.n);
        }
    }
}
