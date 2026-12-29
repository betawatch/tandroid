// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly4 b;

    public /* synthetic */ hy4(ly4 ly4Var, byte b) {
        this.a = b;
        this.b = ly4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ly4 ly4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ly4Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ly4Var.g0) != null && valueAnimator.isRunning())) {
                    ly4Var.j(ly4Var.P);
                    break;
                } else {
                    ly4Var.n();
                    break;
                }
                break;
            default:
                ly4Var.l();
                break;
        }
    }
}
