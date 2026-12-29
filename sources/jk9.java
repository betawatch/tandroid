// default package

import android.os.Looper;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class jk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kk9 b;

    public /* synthetic */ jk9(kk9 kk9Var, byte b) {
        this.a = b;
        this.b = kk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kk9 kk9Var = this.b;
        switch (b) {
            case 0:
                hw6 hw6Var = kk9Var.x;
                jk9 jk9Var = kk9Var.s;
                if (jk9Var != null) {
                    kk9Var.cancelRunnable(jk9Var);
                    kk9Var.s = null;
                }
                kk9Var.cancelRunnable(hw6Var);
                kk9Var.postRunnable(hw6Var);
                break;
            case 1:
                kk9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                kk9Var.s = null;
                kk9Var.x.run();
                break;
        }
    }
}
