// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cz extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f32 b;

    public /* synthetic */ cz(f32 f32Var, byte b) {
        this.a = b;
        this.b = f32Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = f32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    f32Var.y = null;
                    f32Var.E = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = f32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    f32Var.y = null;
                    f32Var.E = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        fya fyaVar;
        byte b = this.a;
        f32 f32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = f32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    f32Var.y = null;
                    f32Var.E = (byte) 0;
                    bm.f3(new bz(this, (byte) 0));
                }
                dv7.e().k(dv7.m1, 512);
                break;
            case 1:
                if (f32Var.A3 == animator) {
                    f32Var.A3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = f32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (fyaVar = f32Var.R3) != null && !fyaVar.f) {
                    yo1 yo1Var = f32Var.T3;
                    f32Var.T3 = null;
                    if (yo1Var != null) {
                        yo1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
