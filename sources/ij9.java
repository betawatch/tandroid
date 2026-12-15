// default package

import android.os.Looper;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj9 b;

    public /* synthetic */ ij9(jj9 jj9Var, byte b) {
        this.a = b;
        this.b = jj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jj9 jj9Var = this.b;
        switch (b) {
            case 0:
                dd7 dd7Var = jj9Var.x;
                ij9 ij9Var = jj9Var.s;
                if (ij9Var != null) {
                    jj9Var.cancelRunnable(ij9Var);
                    jj9Var.s = null;
                }
                jj9Var.cancelRunnable(dd7Var);
                jj9Var.postRunnable(dd7Var);
                break;
            case 1:
                jj9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                jj9Var.s = null;
                jj9Var.x.run();
                break;
        }
    }
}
