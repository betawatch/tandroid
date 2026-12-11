// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya7 b;

    public /* synthetic */ oa7(ya7 ya7Var, byte b) {
        this.a = b;
        this.b = ya7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ya7 ya7Var = this.b;
        switch (b) {
            case 0:
                boolean z = ya7Var.d0.d.r;
                bv bvVar = ya7Var.f;
                if (!z) {
                    bvVar.B0(bvVar.computeVerticalScrollRange() - (bvVar.computeVerticalScrollExtent() + bvVar.computeVerticalScrollOffset()), ru7.Y3, xc2.V);
                    break;
                } else {
                    bvVar.B0(-bvVar.computeVerticalScrollOffset(), ru7.Y3, xc2.V);
                    break;
                }
            default:
                ya7Var.g(true, false);
                break;
        }
    }
}
