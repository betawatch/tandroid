// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qn8 extends to {
    public final /* synthetic */ byte b;
    public final /* synthetic */ tn8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qn8(tn8 tn8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = tn8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = tn8Var;
                break;
        }
    }

    @Override // to
    public final void b(Object obj, float f) {
        byte b = this.b;
        tn8 tn8Var = this.c;
        switch (b) {
            case 0:
                tn8Var.r = f;
                ((tn8) obj).invalidate();
                break;
            default:
                tn8Var.n = f;
                ((tn8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        tn8 tn8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(tn8Var.r);
            default:
                return Float.valueOf(tn8Var.n);
        }
    }
}
