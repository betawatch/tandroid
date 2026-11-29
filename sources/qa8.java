// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qa8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ta8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa8(ta8 ta8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ta8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = ta8Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        ta8 ta8Var = this.c;
        switch (b) {
            case 0:
                ta8Var.r = f;
                ((ta8) obj).invalidate();
                break;
            default:
                ta8Var.n = f;
                ((ta8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        ta8 ta8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(ta8Var.r);
            default:
                return Float.valueOf(ta8Var.n);
        }
    }
}
