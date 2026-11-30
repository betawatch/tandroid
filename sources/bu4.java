// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bu4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu4 b;

    public /* synthetic */ bu4(fu4 fu4Var, byte b) {
        this.a = b;
        this.b = fu4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        fu4 fu4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = fu4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = fu4Var.d0) != null && valueAnimator.isRunning())) {
                    fu4Var.j(fu4Var.M);
                    break;
                } else {
                    fu4Var.n();
                    break;
                }
                break;
            default:
                fu4Var.l();
                break;
        }
    }
}
