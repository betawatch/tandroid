// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class nw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rw4 b;

    public /* synthetic */ nw4(rw4 rw4Var, byte b) {
        this.a = b;
        this.b = rw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        rw4 rw4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = rw4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = rw4Var.d0) != null && valueAnimator.isRunning())) {
                    rw4Var.j(rw4Var.M);
                    break;
                } else {
                    rw4Var.n();
                    break;
                }
                break;
            default:
                rw4Var.l();
                break;
        }
    }
}
