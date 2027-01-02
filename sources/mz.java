// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mz extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f12 b;

    public /* synthetic */ mz(f12 f12Var, byte b) {
        this.a = b;
        this.b = f12Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        f12 f12Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = f12Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    f12Var.y = null;
                    f12Var.H = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = f12Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    f12Var.y = null;
                    f12Var.H = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        eoa eoaVar;
        byte b = this.a;
        f12 f12Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = f12Var.y;
                byte b2 = 1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    f12Var.y = null;
                    f12Var.H = (byte) 0;
                    pm.h3(new lz(this, b2));
                }
                jq7.e().k(jq7.m1, 512);
                break;
            case 1:
                if (f12Var.D3 == animator) {
                    f12Var.D3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = f12Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (eoaVar = f12Var.U3) != null && !eoaVar.f) {
                    jo1 jo1Var = f12Var.W3;
                    f12Var.W3 = null;
                    if (jo1Var != null) {
                        jo1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
