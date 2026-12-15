// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ug8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ xg8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug8(xg8 xg8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = xg8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = xg8Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        xg8 xg8Var = this.c;
        switch (b) {
            case 0:
                xg8Var.r = f;
                ((xg8) obj).invalidate();
                break;
            default:
                xg8Var.n = f;
                ((xg8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        xg8 xg8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(xg8Var.r);
            default:
                return Float.valueOf(xg8Var.n);
        }
    }
}
