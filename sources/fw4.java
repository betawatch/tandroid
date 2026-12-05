// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw4 b;

    public /* synthetic */ fw4(jw4 jw4Var, byte b) {
        this.a = b;
        this.b = jw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        jw4 jw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = jw4Var.d0) != null && valueAnimator.isRunning())) {
                    jw4Var.j(jw4Var.M);
                    break;
                } else {
                    jw4Var.n();
                    break;
                }
                break;
            default:
                jw4Var.l();
                break;
        }
    }
}
