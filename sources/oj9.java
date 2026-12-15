// default package

import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj9 b;

    public /* synthetic */ oj9(pj9 pj9Var, byte b) {
        this.a = b;
        this.b = pj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pj9 pj9Var = this.b;
        switch (b) {
            case 0:
                jd7 jd7Var = pj9Var.x;
                oj9 oj9Var = pj9Var.s;
                if (oj9Var != null) {
                    pj9Var.cancelRunnable(oj9Var);
                    pj9Var.s = null;
                }
                pj9Var.cancelRunnable(jd7Var);
                pj9Var.postRunnable(jd7Var);
                break;
            case 1:
                pj9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                pj9Var.s = null;
                pj9Var.x.run();
                break;
        }
    }
}
