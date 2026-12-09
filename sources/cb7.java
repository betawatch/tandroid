// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lb7 b;

    public /* synthetic */ cb7(lb7 lb7Var, byte b) {
        this.a = b;
        this.b = lb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = lb7Var.d0.d.r;
                cv cvVar = lb7Var.f;
                if (!z) {
                    cvVar.B0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), dv7.Y3, zc2.V);
                    break;
                } else {
                    cvVar.B0(-cvVar.computeVerticalScrollOffset(), dv7.Y3, zc2.V);
                    break;
                }
            default:
                lb7Var.g(true, false);
                break;
        }
    }
}
