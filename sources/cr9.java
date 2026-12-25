// default package

import android.os.Looper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class cr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr9 b;

    public /* synthetic */ cr9(dr9 dr9Var, byte b) {
        this.a = b;
        this.b = dr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dr9 dr9Var = this.b;
        switch (b) {
            case 0:
                vj7 vj7Var = dr9Var.x;
                cr9 cr9Var = dr9Var.s;
                if (cr9Var != null) {
                    dr9Var.cancelRunnable(cr9Var);
                    dr9Var.s = null;
                }
                dr9Var.cancelRunnable(vj7Var);
                dr9Var.postRunnable(vj7Var);
                break;
            case 1:
                dr9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                dr9Var.s = null;
                dr9Var.x.run();
                break;
        }
    }
}
