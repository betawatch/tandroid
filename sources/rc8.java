// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rc8 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uc8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rc8(uc8 uc8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = uc8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = uc8Var;
                break;
        }
    }

    @Override // qn
    public final void c(Object obj, float f) {
        byte b = this.b;
        uc8 uc8Var = this.c;
        switch (b) {
            case 0:
                uc8Var.r = f;
                ((uc8) obj).invalidate();
                break;
            default:
                uc8Var.n = f;
                ((uc8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        uc8 uc8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(uc8Var.r);
            default:
                return Float.valueOf(uc8Var.n);
        }
    }
}
