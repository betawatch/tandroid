// default package

import android.os.Looper;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ds9 b;

    public /* synthetic */ cs9(ds9 ds9Var, byte b) {
        this.a = b;
        this.b = ds9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ds9 ds9Var = this.b;
        switch (b) {
            case 0:
                kk7 kk7Var = ds9Var.x;
                cs9 cs9Var = ds9Var.s;
                if (cs9Var != null) {
                    ds9Var.cancelRunnable(cs9Var);
                    ds9Var.s = null;
                }
                ds9Var.cancelRunnable(kk7Var);
                ds9Var.postRunnable(kk7Var);
                break;
            case 1:
                ds9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                ds9Var.s = null;
                ds9Var.x.run();
                break;
        }
    }
}
