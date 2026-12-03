// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class jl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml9 b;

    public /* synthetic */ jl9(ml9 ml9Var, byte b) {
        this.a = b;
        this.b = ml9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ml9 ml9Var = this.b;
        switch (b) {
            case 0:
                if (ml9Var.A2 >= 0) {
                    long uptimeMillis = (ml9Var.z2 + 500) - SystemClock.uptimeMillis();
                    if (uptimeMillis > 0 && ml9Var.isFocused()) {
                        ml9Var.postDelayed(this, uptimeMillis);
                        break;
                    } else {
                        int i = ml9Var.A2;
                        ml9Var.A2 = -1;
                        ml9Var.setInputType(i);
                        break;
                    }
                }
                break;
            default:
                if (!wtb.f1()) {
                    ml9Var.K();
                    break;
                } else {
                    ml9Var.postDelayed(this, 100L);
                    break;
                }
        }
    }
}
