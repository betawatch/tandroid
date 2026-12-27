// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ di7 b;

    public /* synthetic */ uh7(di7 di7Var, byte b) {
        this.a = b;
        this.b = di7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        di7 di7Var = this.b;
        switch (b) {
            case 0:
                boolean z = di7Var.g0.d.r;
                cw cwVar = di7Var.f;
                if (!z) {
                    cwVar.D0(cwVar.computeVerticalScrollRange() - (cwVar.computeVerticalScrollExtent() + cwVar.computeVerticalScrollOffset()), q28.Y3, xe2.V);
                    break;
                } else {
                    cwVar.D0(-cwVar.computeVerticalScrollOffset(), q28.Y3, xe2.V);
                    break;
                }
            default:
                di7Var.g(true, false);
                break;
        }
    }
}
