// default package

import android.os.Looper;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh9 b;

    public /* synthetic */ mh9(nh9 nh9Var, byte b) {
        this.a = b;
        this.b = nh9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nh9 nh9Var = this.b;
        switch (b) {
            case 0:
                q97 q97Var = nh9Var.x;
                mh9 mh9Var = nh9Var.s;
                if (mh9Var != null) {
                    nh9Var.cancelRunnable(mh9Var);
                    nh9Var.s = null;
                }
                nh9Var.cancelRunnable(q97Var);
                nh9Var.postRunnable(q97Var);
                break;
            case 1:
                nh9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                nh9Var.s = null;
                nh9Var.x.run();
                break;
        }
    }
}
