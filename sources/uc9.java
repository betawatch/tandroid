// default package

import android.os.Looper;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc9 b;

    public /* synthetic */ uc9(vc9 vc9Var, byte b) {
        this.a = b;
        this.b = vc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vc9 vc9Var = this.b;
        switch (b) {
            case 0:
                uj7 uj7Var = vc9Var.x;
                uc9 uc9Var = vc9Var.s;
                if (uc9Var != null) {
                    vc9Var.cancelRunnable(uc9Var);
                    vc9Var.s = null;
                }
                vc9Var.cancelRunnable(uj7Var);
                vc9Var.postRunnable(uj7Var);
                break;
            case 1:
                vc9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                vc9Var.s = null;
                vc9Var.x.run();
                break;
        }
    }
}
