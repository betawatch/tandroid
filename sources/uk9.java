// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class uk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk9 b;

    public /* synthetic */ uk9(xk9 xk9Var, byte b) {
        this.a = b;
        this.b = xk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                if (xk9Var.A2 >= 0) {
                    long uptimeMillis = (xk9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && xk9Var.isFocused()) {
                        xk9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = xk9Var.A2;
                        xk9Var.A2 = -1;
                        xk9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!etb.f1()) {
                    xk9Var.J();
                    break;
                } else {
                    xk9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
