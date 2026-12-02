// default package

import android.os.Looper;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf9 b;

    public /* synthetic */ gf9(hf9 hf9Var, byte b) {
        this.a = b;
        this.b = hf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hf9 hf9Var = this.b;
        switch (b) {
            case 0:
                f87 f87Var = hf9Var.x;
                gf9 gf9Var = hf9Var.s;
                if (gf9Var != null) {
                    hf9Var.cancelRunnable(gf9Var);
                    hf9Var.s = null;
                }
                hf9Var.cancelRunnable(f87Var);
                hf9Var.postRunnable(f87Var);
                break;
            case 1:
                hf9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                hf9Var.s = null;
                hf9Var.x.run();
                break;
        }
    }
}
