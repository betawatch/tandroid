// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class mn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn9 b;

    public /* synthetic */ mn9(pn9 pn9Var, byte b) {
        this.a = b;
        this.b = pn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pn9 pn9Var = this.b;
        switch (b) {
            case 0:
                if (pn9Var.A2 >= 0) {
                    long uptimeMillis = (pn9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && pn9Var.isFocused()) {
                        pn9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = pn9Var.A2;
                        pn9Var.A2 = -1;
                        pn9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!jwb.h1()) {
                    pn9Var.K();
                    break;
                } else {
                    pn9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
