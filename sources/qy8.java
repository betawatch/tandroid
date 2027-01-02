// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class qy8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ry8 b;

    public /* synthetic */ qy8(ry8 ry8Var, byte b) {
        this.a = b;
        this.b = ry8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ry8 ry8Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = ry8Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ry8Var.s = null;
                    ry8Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = ry8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ry8Var.s = null;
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
        ry8 ry8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ry8Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ry8Var.h = null;
                }
                jq7.e().k(jq7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = ry8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ry8Var.s = null;
                    if (ry8Var.x) {
                        ry8Var.setLayerType(0, null);
                    }
                }
                jq7.e().k(jq7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = ry8Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ry8Var.s = null;
                    pm.h3(new xs8(this, (byte) 9));
                }
                jq7.e().k(jq7.m1, 512);
                break;
        }
    }
}
