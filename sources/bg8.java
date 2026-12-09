// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class bg8 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ eg8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg8(eg8 eg8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = eg8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = eg8Var;
                break;
        }
    }

    @Override // ro
    public final void c(Object obj, float f) {
        byte b = this.b;
        eg8 eg8Var = this.c;
        switch (b) {
            case 0:
                eg8Var.r = f;
                ((eg8) obj).invalidate();
                break;
            default:
                eg8Var.n = f;
                ((eg8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        eg8 eg8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(eg8Var.r);
            default:
                return Float.valueOf(eg8Var.n);
        }
    }
}
