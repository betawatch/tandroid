// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ax4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ex4 b;

    public /* synthetic */ ax4(ex4 ex4Var, byte b) {
        this.a = b;
        this.b = ex4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ex4 ex4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ex4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ex4Var.d0) != null && valueAnimator.isRunning())) {
                    ex4Var.j(ex4Var.M);
                    break;
                } else {
                    ex4Var.n();
                    break;
                }
                break;
            default:
                ex4Var.l();
                break;
        }
    }
}
