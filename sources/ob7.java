// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ob7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb7 b;

    public /* synthetic */ ob7(xb7 xb7Var, byte b) {
        this.a = b;
        this.b = xb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xb7 xb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = xb7Var.d0.d.r;
                cv cvVar = xb7Var.f;
                if (!z) {
                    cvVar.C0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), sv7.Y3, cd2.V);
                    break;
                } else {
                    cvVar.C0(-cvVar.computeVerticalScrollOffset(), sv7.Y3, cd2.V);
                    break;
                }
            default:
                xb7Var.g(true, false);
                break;
        }
    }
}
