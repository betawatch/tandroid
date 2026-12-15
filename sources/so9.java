// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class so9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo9 b;

    public /* synthetic */ so9(vo9 vo9Var, byte b) {
        this.a = b;
        this.b = vo9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vo9 vo9Var = this.b;
        switch (b) {
            case 0:
                if (vo9Var.A2 >= 0) {
                    long uptimeMillis = (vo9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && vo9Var.isFocused()) {
                        vo9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = vo9Var.A2;
                        vo9Var.A2 = -1;
                        vo9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!vxb.f1()) {
                    vo9Var.K();
                    break;
                } else {
                    vo9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
