// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class tk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk9 b;

    public /* synthetic */ tk9(wk9 wk9Var, byte b) {
        this.a = b;
        this.b = wk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wk9 wk9Var = this.b;
        switch (b) {
            case 0:
                if (wk9Var.A2 >= 0) {
                    long uptimeMillis = (wk9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && wk9Var.isFocused()) {
                        wk9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = wk9Var.A2;
                        wk9Var.A2 = -1;
                        wk9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!ctb.f1()) {
                    wk9Var.J();
                    break;
                } else {
                    wk9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
