// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ua8 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xa8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua8(xa8 xa8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = xa8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = xa8Var;
                break;
        }
    }

    @Override // gp
    public final void c(Object obj, float f) {
        byte b = this.b;
        xa8 xa8Var = this.c;
        switch (b) {
            case 0:
                xa8Var.r = f;
                ((xa8) obj).invalidate();
                break;
            default:
                xa8Var.n = f;
                ((xa8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        xa8 xa8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(xa8Var.r);
            default:
                return Float.valueOf(xa8Var.n);
        }
    }
}
