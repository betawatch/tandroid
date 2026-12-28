// default package

import android.os.Looper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ri9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ si9 b;

    public /* synthetic */ ri9(si9 si9Var, byte b) {
        this.a = b;
        this.b = si9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        si9 si9Var = this.b;
        switch (b) {
            case 0:
                bv6 bv6Var = si9Var.x;
                ri9 ri9Var = si9Var.s;
                if (ri9Var != null) {
                    si9Var.cancelRunnable(ri9Var);
                    si9Var.s = null;
                }
                si9Var.cancelRunnable(bv6Var);
                si9Var.postRunnable(bv6Var);
                break;
            case 1:
                si9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                si9Var.s = null;
                si9Var.x.run();
                break;
        }
    }
}
