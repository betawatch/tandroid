// default package

import android.os.Looper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ed9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd9 b;

    public /* synthetic */ ed9(fd9 fd9Var, byte b) {
        this.a = b;
        this.b = fd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fd9 fd9Var = this.b;
        switch (b) {
            case 0:
                pk7 pk7Var = fd9Var.x;
                ed9 ed9Var = fd9Var.s;
                if (ed9Var != null) {
                    fd9Var.cancelRunnable(ed9Var);
                    fd9Var.s = null;
                }
                fd9Var.cancelRunnable(pk7Var);
                fd9Var.postRunnable(pk7Var);
                break;
            case 1:
                fd9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                fd9Var.s = null;
                fd9Var.x.run();
                break;
        }
    }
}
