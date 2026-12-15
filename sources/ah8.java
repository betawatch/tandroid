// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ah8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dh8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah8(dh8 dh8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = dh8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = dh8Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        dh8 dh8Var = this.c;
        switch (b) {
            case 0:
                dh8Var.r = f;
                ((dh8) obj).invalidate();
                break;
            default:
                dh8Var.n = f;
                ((dh8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        dh8 dh8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(dh8Var.r);
            default:
                return Float.valueOf(dh8Var.n);
        }
    }
}
