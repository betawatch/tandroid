// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class tq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq9 b;

    public /* synthetic */ tq9(wq9 wq9Var, byte b) {
        this.a = b;
        this.b = wq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wq9 wq9Var = this.b;
        switch (b) {
            case 0:
                if (wq9Var.A2 >= 0) {
                    long uptimeMillis = (wq9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && wq9Var.isFocused()) {
                        wq9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = wq9Var.A2;
                        wq9Var.A2 = -1;
                        wq9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!p0c.f1()) {
                    wq9Var.K();
                    break;
                } else {
                    wq9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
