// default package

import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qi9 b;

    public /* synthetic */ pi9(qi9 qi9Var, byte b) {
        this.a = b;
        this.b = qi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qi9 qi9Var = this.b;
        switch (b) {
            case 0:
                va7 va7Var = qi9Var.x;
                pi9 pi9Var = qi9Var.s;
                if (pi9Var != null) {
                    qi9Var.cancelRunnable(pi9Var);
                    qi9Var.s = null;
                }
                qi9Var.cancelRunnable(va7Var);
                qi9Var.postRunnable(va7Var);
                break;
            case 1:
                qi9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                qi9Var.s = null;
                qi9Var.x.run();
                break;
        }
    }
}
