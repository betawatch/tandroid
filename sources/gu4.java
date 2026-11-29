// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku4 b;

    public /* synthetic */ gu4(ku4 ku4Var, byte b) {
        this.a = b;
        this.b = ku4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ku4 ku4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ku4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ku4Var.d0) != null && valueAnimator.isRunning())) {
                    ku4Var.j(ku4Var.M);
                    break;
                } else {
                    ku4Var.n();
                    break;
                }
                break;
            default:
                ku4Var.l();
                break;
        }
    }
}
