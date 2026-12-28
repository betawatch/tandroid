// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky4 b;

    public /* synthetic */ gy4(ky4 ky4Var, byte b) {
        this.a = b;
        this.b = ky4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ky4 ky4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ky4Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ky4Var.g0) != null && valueAnimator.isRunning())) {
                    ky4Var.j(ky4Var.P);
                    break;
                } else {
                    ky4Var.n();
                    break;
                }
                break;
            default:
                ky4Var.l();
                break;
        }
    }
}
