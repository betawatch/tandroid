// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fa8 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ia8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa8(ia8 ia8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ia8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = ia8Var;
                break;
        }
    }

    @Override // qn
    public final void c(Object obj, float f) {
        byte b = this.b;
        ia8 ia8Var = this.c;
        switch (b) {
            case 0:
                ia8Var.r = f;
                ((ia8) obj).invalidate();
                break;
            default:
                ia8Var.n = f;
                ((ia8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        ia8 ia8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(ia8Var.r);
            default:
                return Float.valueOf(ia8Var.n);
        }
    }
}
