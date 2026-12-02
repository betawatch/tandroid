// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
