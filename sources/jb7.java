// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb7 b;

    public /* synthetic */ jb7(sb7 sb7Var, byte b) {
        this.a = b;
        this.b = sb7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = sb7Var.d0.d.r;
                cv cvVar = sb7Var.f;
                if (!z) {
                    cvVar.C0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), ov7.Y3, cd2.V);
                    break;
                } else {
                    cvVar.C0(-cvVar.computeVerticalScrollOffset(), ov7.Y3, cd2.V);
                    break;
                }
            default:
                sb7Var.g(true, false);
                break;
        }
    }
}
