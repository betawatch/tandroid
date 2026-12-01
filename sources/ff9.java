// default package

import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ff9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf9 b;

    public /* synthetic */ ff9(gf9 gf9Var, byte b) {
        this.a = b;
        this.b = gf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gf9 gf9Var = this.b;
        switch (b) {
            case 0:
                g87 g87Var = gf9Var.x;
                ff9 ff9Var = gf9Var.s;
                if (ff9Var != null) {
                    gf9Var.cancelRunnable(ff9Var);
                    gf9Var.s = null;
                }
                gf9Var.cancelRunnable(g87Var);
                gf9Var.postRunnable(g87Var);
                break;
            case 1:
                gf9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                gf9Var.s = null;
                gf9Var.x.run();
                break;
        }
    }
}
