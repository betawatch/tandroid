// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd7 b;

    public /* synthetic */ sc7(bd7 bd7Var, byte b) {
        this.a = b;
        this.b = bd7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bd7 bd7Var = this.b;
        switch (b) {
            case 0:
                boolean z = bd7Var.d0.d.r;
                cv cvVar = bd7Var.f;
                if (!z) {
                    cvVar.D0(cvVar.computeVerticalScrollRange() - (cvVar.computeVerticalScrollExtent() + cvVar.computeVerticalScrollOffset()), xw7.Y3, bd2.V);
                    break;
                } else {
                    cvVar.D0(-cvVar.computeVerticalScrollOffset(), xw7.Y3, bd2.V);
                    break;
                }
            default:
                bd7Var.g(true, false);
                break;
        }
    }
}
