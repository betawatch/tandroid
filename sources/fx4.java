// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class fx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jx4 b;

    public /* synthetic */ fx4(jx4 jx4Var, byte b) {
        this.a = b;
        this.b = jx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        jx4 jx4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jx4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = jx4Var.d0) != null && valueAnimator.isRunning())) {
                    jx4Var.j(jx4Var.M);
                    break;
                } else {
                    jx4Var.n();
                    break;
                }
                break;
            default:
                jx4Var.l();
                break;
        }
    }
}
