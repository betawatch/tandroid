// default package

import android.os.Looper;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi9 b;

    public /* synthetic */ gi9(hi9 hi9Var, byte b) {
        this.a = b;
        this.b = hi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hi9 hi9Var = this.b;
        switch (b) {
            case 0:
                ic7 ic7Var = hi9Var.x;
                gi9 gi9Var = hi9Var.s;
                if (gi9Var != null) {
                    hi9Var.cancelRunnable(gi9Var);
                    hi9Var.s = null;
                }
                hi9Var.cancelRunnable(ic7Var);
                hi9Var.postRunnable(ic7Var);
                break;
            case 1:
                hi9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                hi9Var.s = null;
                hi9Var.x.run();
                break;
        }
    }
}
