// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz4 implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iz4 b;

    public /* synthetic */ fz4(iz4 iz4Var, byte b) {
        this.a = b;
        this.b = iz4Var;
    }

    @Override // su3
    public final void a(nva nvaVar, float f, float f2) {
        byte b = this.a;
        iz4 iz4Var = this.b;
        switch (b) {
            case 0:
                iz4Var.b(f / 1000.0f);
                break;
            default:
                iz4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
