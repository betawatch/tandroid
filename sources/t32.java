// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                    v32Var.w = nsb.l(new StringBuilder("+"), v32Var.f.phone, ob8.f());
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
