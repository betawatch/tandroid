// default package

import android.os.Looper;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ch9 b;

    public /* synthetic */ bh9(ch9 ch9Var, byte b) {
        this.a = b;
        this.b = ch9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ch9 ch9Var = this.b;
        switch (b) {
            case 0:
                k97 k97Var = ch9Var.x;
                bh9 bh9Var = ch9Var.s;
                if (bh9Var != null) {
                    ch9Var.cancelRunnable(bh9Var);
                    ch9Var.s = null;
                }
                ch9Var.cancelRunnable(k97Var);
                ch9Var.postRunnable(k97Var);
                break;
            case 1:
                ch9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                ch9Var.s = null;
                ch9Var.x.run();
                break;
        }
    }
}
