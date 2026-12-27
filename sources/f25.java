// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class f25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j25 b;

    public /* synthetic */ f25(j25 j25Var, byte b) {
        this.a = b;
        this.b = j25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        j25 j25Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j25Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = j25Var.g0) != null && valueAnimator.isRunning())) {
                    j25Var.j(j25Var.P);
                    break;
                } else {
                    j25Var.n();
                    break;
                }
                break;
            default:
                j25Var.l();
                break;
        }
    }
}
