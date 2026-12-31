// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vv4 b;

    public /* synthetic */ rv4(vv4 vv4Var, byte b) {
        this.a = b;
        this.b = vv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        vv4 vv4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = vv4Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = vv4Var.g0) != null && valueAnimator.isRunning())) {
                    vv4Var.j(vv4Var.P);
                    break;
                } else {
                    vv4Var.n();
                    break;
                }
                break;
            default:
                vv4Var.l();
                break;
        }
    }
}
