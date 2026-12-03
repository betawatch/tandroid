// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hd8 extends fo {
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

    @Override // fo
    public final void c(Object obj, float f) {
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
