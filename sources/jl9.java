// default package

import android.os.Looper;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kl9 b;

    public /* synthetic */ jl9(kl9 kl9Var, byte b) {
        this.a = b;
        this.b = kl9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kl9 kl9Var = this.b;
        switch (b) {
            case 0:
                ke7 ke7Var = kl9Var.x;
                jl9 jl9Var = kl9Var.s;
                if (jl9Var != null) {
                    kl9Var.cancelRunnable(jl9Var);
                    kl9Var.s = null;
                }
                kl9Var.cancelRunnable(ke7Var);
                kl9Var.postRunnable(ke7Var);
                break;
            case 1:
                kl9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                kl9Var.s = null;
                kl9Var.x.run();
                break;
        }
    }
}
