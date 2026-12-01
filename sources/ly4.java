// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly4 implements zt3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy4 b;

    public /* synthetic */ ly4(oy4 oy4Var, byte b) {
        this.a = b;
        this.b = oy4Var;
    }

    @Override // zt3
    public final void a(tua tuaVar, float f, float f2) {
        byte b = this.a;
        oy4 oy4Var = this.b;
        switch (b) {
            case 0:
                oy4Var.b(f / 1000.0f);
                break;
            default:
                oy4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
