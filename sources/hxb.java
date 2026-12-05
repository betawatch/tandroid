// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hxb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cyb b;

    public /* synthetic */ hxb(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cyb cybVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                cybVar.z0.invalidate();
                cybVar.y0[1].setVisibility(8);
                cybVar.e2 = null;
                break;
            case 1:
                cybVar.D0 = null;
                break;
            case 2:
                if (cybVar.F0.getTag() == null) {
                    cybVar.F0.setVisibility(4);
                }
                cybVar.J0 = null;
                break;
            case 3:
                if (cybVar.G0.getTag() == null) {
                    cybVar.G0.setVisibility(4);
                }
                cybVar.K0 = null;
                break;
            case 4:
                hi1 hi1Var = cybVar.j2;
                if (hi1Var != null) {
                    if (hi1Var.getParent() != null) {
                        ((ViewGroup) cybVar.j2.getParent()).removeView(cybVar.j2);
                    }
                    cybVar.j2 = null;
                }
                cybVar.l2 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                if (!cybVar.r1.b()) {
                    cybVar.T1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
