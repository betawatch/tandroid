// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class k25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o25 b;

    public /* synthetic */ k25(o25 o25Var, byte b) {
        this.a = b;
        this.b = o25Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ValueAnimator valueAnimator;
        byte b = this.a;
        o25 o25Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = o25Var.h0;
                if ((animatorSet != null && animatorSet.isRunning()) || ((valueAnimator = o25Var.g0) != null && valueAnimator.isRunning())) {
                    o25Var.j(o25Var.P);
                    break;
                } else {
                    o25Var.n();
                    break;
                }
                break;
            default:
                o25Var.l();
                break;
        }
    }
}
