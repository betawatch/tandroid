// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pg8 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sg8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pg8(sg8 sg8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = sg8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = sg8Var;
                break;
        }
    }

    @Override // ep
    public final void c(Object obj, float f) {
        byte b = this.b;
        sg8 sg8Var = this.c;
        switch (b) {
            case 0:
                sg8Var.r = f;
                ((sg8) obj).invalidate();
                break;
            default:
                sg8Var.n = f;
                ((sg8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        sg8 sg8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(sg8Var.r);
            default:
                return Float.valueOf(sg8Var.n);
        }
    }
}
