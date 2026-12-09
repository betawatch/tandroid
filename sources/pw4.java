// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tw4 b;

    public /* synthetic */ pw4(tw4 tw4Var, byte b) {
        this.a = b;
        this.b = tw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        tw4 tw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = tw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = tw4Var.d0) != null && valueAnimator.isRunning())) {
                    tw4Var.j(tw4Var.M);
                    break;
                } else {
                    tw4Var.n();
                    break;
                }
                break;
            default:
                tw4Var.l();
                break;
        }
    }
}
