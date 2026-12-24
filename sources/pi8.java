// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pi8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ si8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pi8(si8 si8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = si8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = si8Var;
                break;
        }
    }

    @Override // so
    public final void c(Object obj, float f) {
        byte b = this.b;
        si8 si8Var = this.c;
        switch (b) {
            case 0:
                si8Var.r = f;
                ((si8) obj).invalidate();
                break;
            default:
                si8Var.n = f;
                ((si8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        si8 si8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(si8Var.r);
            default:
                return Float.valueOf(si8Var.n);
        }
    }
}
