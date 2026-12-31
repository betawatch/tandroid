// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class md8 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pd8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md8(pd8 pd8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = pd8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = pd8Var;
                break;
        }
    }

    @Override // gp
    public final void c(Object obj, float f) {
        byte b = this.b;
        pd8 pd8Var = this.c;
        switch (b) {
            case 0:
                pd8Var.r = f;
                ((pd8) obj).invalidate();
                break;
            default:
                pd8Var.n = f;
                ((pd8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        pd8 pd8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(pd8Var.r);
            default:
                return Float.valueOf(pd8Var.n);
        }
    }
}
