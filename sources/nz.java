// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nz extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s12 b;

    public /* synthetic */ nz(s12 s12Var, byte b) {
        this.a = b;
        this.b = s12Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s12Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    s12Var.y = null;
                    s12Var.H = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = s12Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    s12Var.y = null;
                    s12Var.H = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ata ataVar;
        byte b = this.a;
        s12 s12Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s12Var.y;
                byte b2 = 1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    s12Var.y = null;
                    s12Var.H = (byte) 0;
                    pm.h3(new mz(this, b2));
                }
                ws7.e().k(ws7.m1, 512);
                break;
            case 1:
                if (s12Var.D3 == animator) {
                    s12Var.D3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = s12Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (ataVar = s12Var.U3) != null && !ataVar.f) {
                    qo1 qo1Var = s12Var.W3;
                    s12Var.W3 = null;
                    if (qo1Var != null) {
                        qo1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
