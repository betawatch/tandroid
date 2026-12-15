// default package

import android.os.Looper;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mj9 b;

    public /* synthetic */ lj9(mj9 mj9Var, byte b) {
        this.a = b;
        this.b = mj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mj9 mj9Var = this.b;
        switch (b) {
            case 0:
                gd7 gd7Var = mj9Var.x;
                lj9 lj9Var = mj9Var.s;
                if (lj9Var != null) {
                    mj9Var.cancelRunnable(lj9Var);
                    mj9Var.s = null;
                }
                mj9Var.cancelRunnable(gd7Var);
                mj9Var.postRunnable(gd7Var);
                break;
            case 1:
                mj9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                mj9Var.s = null;
                mj9Var.x.run();
                break;
        }
    }
}
