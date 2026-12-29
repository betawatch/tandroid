// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ii8 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ li8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ii8(li8 li8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = li8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = li8Var;
                break;
        }
    }

    @Override // ep
    public final void c(Object obj, float f) {
        byte b = this.b;
        li8 li8Var = this.c;
        switch (b) {
            case 0:
                li8Var.r = f;
                ((li8) obj).invalidate();
                break;
            default:
                li8Var.n = f;
                ((li8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        li8 li8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(li8Var.r);
            default:
                return Float.valueOf(li8Var.n);
        }
    }
}
