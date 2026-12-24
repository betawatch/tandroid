// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class kx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox4 b;

    public /* synthetic */ kx4(ox4 ox4Var, byte b) {
        this.a = b;
        this.b = ox4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        ox4 ox4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ox4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = ox4Var.d0) != null && valueAnimator.isRunning())) {
                    ox4Var.j(ox4Var.M);
                    break;
                } else {
                    ox4Var.n();
                    break;
                }
                break;
            default:
                ox4Var.l();
                break;
        }
    }
}
