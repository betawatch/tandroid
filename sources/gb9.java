// default package

import android.os.Looper;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb9 b;

    public /* synthetic */ gb9(hb9 hb9Var, byte b) {
        this.a = b;
        this.b = hb9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hb9 hb9Var = this.b;
        switch (b) {
            case 0:
                ci6 ci6Var = hb9Var.x;
                gb9 gb9Var = hb9Var.s;
                if (gb9Var != null) {
                    hb9Var.cancelRunnable(gb9Var);
                    hb9Var.s = null;
                }
                hb9Var.cancelRunnable(ci6Var);
                hb9Var.postRunnable(ci6Var);
                break;
            case 1:
                hb9Var.finish();
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    break;
                }
                break;
            default:
                hb9Var.s = null;
                hb9Var.x.run();
                break;
        }
    }
}
