// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class tc implements bl6, fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ tc(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // fy2
    public final void accept(Object obj) {
        byte b = this.a;
        float f = this.b;
        kx8 kx8Var = (kx8) obj;
        switch (b) {
            case 3:
                kx8Var.e(f);
                break;
            default:
                kx8Var.R(f);
                break;
        }
    }

    @Override // bl6
    public final void invoke(Object obj) {
        ((xw8) obj).r(this.b);
    }
}
