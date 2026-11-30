// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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
