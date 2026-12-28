// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ao9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do9 b;

    public /* synthetic */ ao9(do9 do9Var, byte b) {
        this.a = b;
        this.b = do9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        do9 do9Var = this.b;
        switch (b) {
            case 0:
                if (do9Var.D2 >= 0) {
                    long uptimeMillis = (do9Var.C2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && do9Var.isFocused()) {
                        do9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = do9Var.D2;
                        do9Var.D2 = -1;
                        do9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!aje.g1()) {
                    do9Var.K();
                    break;
                } else {
                    do9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
