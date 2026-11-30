// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
                    f32Var.w = irb.l(new StringBuilder("+"), f32Var.f.phone, ka8.f());
                    f32Var.s = f32Var.f;
                    hl.d3(new d32(f32Var, (byte) 1));
                    break;
                }
                break;
            default:
                f32Var.c.l(f32Var.w, false);
                break;
        }
    }
}
