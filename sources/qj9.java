// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class qj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tj9 b;

    public /* synthetic */ qj9(tj9 tj9Var, byte b) {
        this.a = b;
        this.b = tj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tj9 tj9Var = this.b;
        switch (b) {
            case 0:
                if (tj9Var.A2 >= 0) {
                    long uptimeMillis = (tj9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && tj9Var.isFocused()) {
                        tj9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = tj9Var.A2;
                        tj9Var.A2 = -1;
                        tj9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!xrb.f1()) {
                    tj9Var.J();
                    break;
                } else {
                    tj9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
