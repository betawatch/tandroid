// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class gd8 extends eo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jd8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd8(jd8 jd8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = jd8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = jd8Var;
                break;
        }
    }

    @Override // eo
    public final void b(Object obj, float f) {
        byte b = this.b;
        jd8 jd8Var = this.c;
        switch (b) {
            case 0:
                jd8Var.r = f;
                ((jd8) obj).invalidate();
                break;
            default:
                jd8Var.n = f;
                ((jd8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        jd8 jd8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(jd8Var.r);
            default:
                return Float.valueOf(jd8Var.n);
        }
    }
}
