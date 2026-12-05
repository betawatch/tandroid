// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ey0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0 b;

    public /* synthetic */ ey0(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ly0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ly0Var.y0 = null;
                    ly0Var.z0 = (byte) 0;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = ly0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ly0Var.y0 = null;
                    ly0Var.z0 = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ly0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ly0Var.y0 = null;
                    ly0Var.z0 = (byte) 0;
                    ly0Var.i0();
                    gy0 gy0Var = ly0Var.x0;
                    if (gy0Var != null) {
                        gy0Var.a();
                    }
                    if (ly0Var.J) {
                        ly0Var.c.setLayerType(0, null);
                    }
                    if (ly0Var.V) {
                        WindowManager.LayoutParams attributes = ly0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        ly0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (ly0Var.J0) {
                    rt7.e().k(rt7.m1, 512);
                }
                ly0Var.K0.e();
                break;
            default:
                AnimatorSet animatorSet2 = ly0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ly0Var.y0 = null;
                    ly0Var.z0 = (byte) 0;
                    pl.e3(new ts0(this, (byte) 7));
                }
                rt7.e().k(rt7.m1, 512);
                break;
        }
    }
}
