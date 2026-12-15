// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hx4 b;

    public /* synthetic */ dx4(hx4 hx4Var, byte b) {
        this.a = b;
        this.b = hx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        hx4 hx4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = hx4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = hx4Var.d0) != null && valueAnimator.isRunning())) {
                    hx4Var.j(hx4Var.M);
                    break;
                } else {
                    hx4Var.n();
                    break;
                }
                break;
            default:
                hx4Var.l();
                break;
        }
    }
}
