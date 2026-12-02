// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class dy extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;

    public /* synthetic */ dy(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j22Var.y = null;
                    j22Var.E = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = j22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j22Var.y = null;
                    j22Var.E = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        uua uuaVar;
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j22Var.y = null;
                    j22Var.E = (byte) 0;
                    gl.d3(new c1(this, (byte) 28));
                }
                or7.e().k(100, 512);
                break;
            case 1:
                if (j22Var.A3 == animator) {
                    j22Var.A3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = j22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (uuaVar = j22Var.R3) != null && !uuaVar.f) {
                    co1 co1Var = j22Var.T3;
                    j22Var.T3 = null;
                    if (co1Var != null) {
                        co1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
