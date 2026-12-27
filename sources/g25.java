// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k25 b;

    public /* synthetic */ g25(k25 k25Var, byte b) {
        this.a = b;
        this.b = k25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        k25 k25Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = k25Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = k25Var.g0) != null && valueAnimator.isRunning())) {
                    k25Var.j(k25Var.P);
                    break;
                } else {
                    k25Var.n();
                    break;
                }
                break;
            default:
                k25Var.l();
                break;
        }
    }
}
