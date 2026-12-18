// default package

import android.os.Looper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq9 b;

    public /* synthetic */ kq9(lq9 lq9Var, byte b) {
        this.a = b;
        this.b = lq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lq9 lq9Var = this.b;
        switch (b) {
            case 0:
                zi7 zi7Var = lq9Var.x;
                kq9 kq9Var = lq9Var.s;
                if (kq9Var != null) {
                    lq9Var.cancelRunnable(kq9Var);
                    lq9Var.s = null;
                }
                lq9Var.cancelRunnable(zi7Var);
                lq9Var.postRunnable(zi7Var);
                break;
            case 1:
                lq9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                lq9Var.s = null;
                lq9Var.x.run();
                break;
        }
    }
}
