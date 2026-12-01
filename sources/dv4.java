// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class dv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv4 b;

    public /* synthetic */ dv4(hv4 hv4Var, byte b) {
        this.a = b;
        this.b = hv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        hv4 hv4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = hv4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = hv4Var.d0) != null && valueAnimator.isRunning())) {
                    hv4Var.j(hv4Var.M);
                    break;
                } else {
                    hv4Var.n();
                    break;
                }
                break;
            default:
                hv4Var.l();
                break;
        }
    }
}
