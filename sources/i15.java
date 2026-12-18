// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m15 b;

    public /* synthetic */ i15(m15 m15Var, byte b) {
        this.a = b;
        this.b = m15Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        m15 m15Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = m15Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = m15Var.g0) != null && valueAnimator.isRunning())) {
                    m15Var.j(m15Var.P);
                    break;
                } else {
                    m15Var.n();
                    break;
                }
                break;
            default:
                m15Var.l();
                break;
        }
    }
}
