// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hd8 extends eo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ kd8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd8(kd8 kd8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = kd8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = kd8Var;
                break;
        }
    }

    @Override // eo
    public final void b(Object obj, float f) {
        byte b = this.b;
        kd8 kd8Var = this.c;
        switch (b) {
            case 0:
                kd8Var.r = f;
                ((kd8) obj).invalidate();
                break;
            default:
                kd8Var.n = f;
                ((kd8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        kd8 kd8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(kd8Var.r);
            default:
                return Float.valueOf(kd8Var.n);
        }
    }
}
