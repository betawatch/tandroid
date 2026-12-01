// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s19 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t19 b;

    public /* synthetic */ s19(t19 t19Var, byte b) {
        this.a = b;
        this.b = t19Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        t19 t19Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = t19Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t19Var.s = null;
                    t19Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = t19Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t19Var.s = null;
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
        t19 t19Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = t19Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t19Var.h = null;
                }
                nr7.e().k(100, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = t19Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t19Var.s = null;
                    if (t19Var.x) {
                        t19Var.setLayerType(0, null);
                    }
                }
                nr7.e().k(100, 512);
                break;
            default:
                AnimatorSet animatorSet3 = t19Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    t19Var.s = null;
                    gl.d3(new dl8(this, (byte) 21));
                }
                nr7.e().k(100, 512);
                break;
        }
    }
}
