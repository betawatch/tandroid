// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cv4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gv4 b;

    public /* synthetic */ cv4(gv4 gv4Var, byte b) {
        this.a = b;
        this.b = gv4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        gv4 gv4Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = gv4Var.e0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = gv4Var.d0) != null && valueAnimator.isRunning())) {
                    gv4Var.j(gv4Var.M);
                    break;
                } else {
                    gv4Var.n();
                    break;
                }
                break;
            default:
                gv4Var.l();
                break;
        }
    }
}
