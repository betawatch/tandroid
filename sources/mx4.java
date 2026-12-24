// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx4 b;

    public /* synthetic */ mx4(nx4 nx4Var, byte b) {
        this.a = b;
        this.b = nx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nx4 nx4Var = this.b;
        switch (b) {
            case 0:
                if (nx4Var.d.K == nx4Var) {
                    nx4Var.d.a0 = false;
                    nx4Var.d.b0 = null;
                    nx4Var.d.h();
                    break;
                }
                break;
            default:
                if (nx4Var.d.K == nx4Var && !nx4Var.b) {
                    nx4Var.d.a0 = true;
                    Runnable runnable = nx4Var.d.b0;
                    nx4Var.d.b0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
