// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ez4 implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz4 b;

    public /* synthetic */ ez4(hz4 hz4Var, byte b) {
        this.a = b;
        this.b = hz4Var;
    }

    @Override // su3
    public final void a(mva mvaVar, float f, float f2) {
        byte b = this.a;
        hz4 hz4Var = this.b;
        switch (b) {
            case 0:
                hz4Var.b(f / 1000.0f);
                break;
            default:
                hz4Var.b(Math.max(0.0f, f / 1000.0f));
                break;
        }
    }
}
