// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v32 b;

    public /* synthetic */ t32(v32 v32Var, byte b) {
        this.a = b;
        this.b = v32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        v32 v32Var = this.b;
        switch (b) {
            case 0:
                if (v32Var.f != null) {
                    v32Var.w = psb.l(new StringBuilder("+"), v32Var.f.phone, pb8.f());
                    v32Var.s = v32Var.f;
                    gl.d3(new t32(v32Var, (byte) 1));
                    break;
                }
                break;
            default:
                v32Var.c.l(v32Var.w, false);
                break;
        }
    }
}
