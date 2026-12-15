// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx4 b;

    public /* synthetic */ cx4(gx4 gx4Var, byte b) {
        this.a = b;
        this.b = gx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        gx4 gx4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = gx4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = gx4Var.d0) != null && valueAnimator.isRunning())) {
                    gx4Var.j(gx4Var.M);
                    break;
                } else {
                    gx4Var.n();
                    break;
                }
                break;
            default:
                gx4Var.l();
                break;
        }
    }
}
