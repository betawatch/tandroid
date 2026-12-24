// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cp8 extends tp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fp8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp8(fp8 fp8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = fp8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = fp8Var;
                break;
        }
    }

    @Override // tp
    public final void c(Object obj, float f) {
        byte b = this.b;
        fp8 fp8Var = this.c;
        switch (b) {
            case 0:
                fp8Var.r = f;
                ((fp8) obj).invalidate();
                break;
            default:
                fp8Var.n = f;
                ((fp8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        fp8 fp8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(fp8Var.r);
            default:
                return Float.valueOf(fp8Var.n);
        }
    }
}
