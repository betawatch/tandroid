// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class t19 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u19 b;

    public /* synthetic */ t19(u19 u19Var, byte b) {
        this.a = b;
        this.b = u19Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        u19 u19Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = u19Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u19Var.s = null;
                    u19Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = u19Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    u19Var.s = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u19 u19Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = u19Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    u19Var.h = null;
                }
                or7.e().k(100, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = u19Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    u19Var.s = null;
                    if (u19Var.x) {
                        u19Var.setLayerType(0, null);
                    }
                }
                or7.e().k(100, 512);
                break;
            default:
                AnimatorSet animatorSet3 = u19Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    u19Var.s = null;
                    gl.d3(new bj8(this, (byte) 23));
                }
                or7.e().k(100, 512);
                break;
        }
    }
}
