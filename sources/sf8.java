// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sf8 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ wf8 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sf8(wf8 wf8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = wf8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                break;
            default:
                this.c = wf8Var;
                break;
        }
    }

    @Override // ro
    public final void c(Object obj, float f) {
        byte b = this.b;
        wf8 wf8Var = this.c;
        switch (b) {
            case 0:
                wf8Var.r = f;
                ((wf8) obj).invalidate();
                break;
            default:
                wf8Var.n = f;
                ((wf8) obj).invalidate();
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        wf8 wf8Var = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(wf8Var.r);
            default:
                return Float.valueOf(wf8Var.n);
        }
    }
}
