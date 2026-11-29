// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class si9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi9 b;

    public /* synthetic */ si9(vi9 vi9Var, byte b) {
        this.a = b;
        this.b = vi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vi9 vi9Var = this.b;
        switch (b) {
            case 0:
                if (vi9Var.A2 >= 0) {
                    long uptimeMillis = (vi9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && vi9Var.isFocused()) {
                        vi9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = vi9Var.A2;
                        vi9Var.A2 = -1;
                        vi9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!brb.f1()) {
                    vi9Var.J();
                    break;
                } else {
                    vi9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
