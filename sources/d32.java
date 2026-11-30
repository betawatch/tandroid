// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;

    public /* synthetic */ d32(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                if (f32Var.f != null) {
                    f32Var.w = mqb.k(new StringBuilder("+"), f32Var.f.phone, d98.f());
                    f32Var.s = f32Var.f;
                    gl.d3(new d32(f32Var, (byte) 1));
                    break;
                }
                break;
            default:
                f32Var.c.l(f32Var.w, false);
                break;
        }
    }
}
