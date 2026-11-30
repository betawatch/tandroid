// default package

import android.os.Looper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class be9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce9 b;

    public /* synthetic */ be9(ce9 ce9Var, byte b) {
        this.a = b;
        this.b = ce9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ce9 ce9Var = this.b;
        switch (b) {
            case 0:
                wk7 wk7Var = ce9Var.x;
                be9 be9Var = ce9Var.s;
                if (be9Var != null) {
                    ce9Var.cancelRunnable(be9Var);
                    ce9Var.s = null;
                }
                ce9Var.cancelRunnable(wk7Var);
                ce9Var.postRunnable(wk7Var);
                break;
            case 1:
                ce9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                ce9Var.s = null;
                ce9Var.x.run();
                break;
        }
    }
}
