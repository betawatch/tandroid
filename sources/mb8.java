// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mb8 extends rn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ pb8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mb8(pb8 pb8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = pb8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = pb8Var;
                break;
        }
    }

    @Override // rn
    public final void b(Object obj, float f) {
        byte b = this.b;
        pb8 pb8Var = this.c;
        switch (b) {
            case 0:
                pb8Var.r = f;
                ((pb8) obj).invalidate();
                break;
            default:
                pb8Var.n = f;
                ((pb8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        pb8 pb8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(pb8Var.r);
            default:
                return Float.valueOf(pb8Var.n);
        }
    }
}
