// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fb1 implements su3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb1 b;

    public /* synthetic */ fb1(lb1 lb1Var, byte b) {
        this.a = b;
        this.b = lb1Var;
    }

    @Override // su3
    public final void a(mva mvaVar, float f, float f2) {
        byte b = this.a;
        lb1 lb1Var = this.b;
        switch (b) {
            case 0:
                lb1Var.d0 = lb1Var.P ? f / 500.0f : 1.0f - (f / 500.0f);
                lb1Var.fragmentView.invalidate();
                break;
            default:
                lb1Var.G = f / 500.0f;
                lb1Var.fragmentView.invalidate();
                break;
        }
    }
}
