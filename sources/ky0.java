// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ky0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly0 b;

    public /* synthetic */ ky0(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ly0Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ly0Var.h = null;
                }
                jq7.e().k(jq7.m1, 512);
                break;
            case 1:
                ly0Var.H = 0.0f;
                ny0 ny0Var = ly0Var.K;
                ny0Var.b.setTranslationX(0.0f);
                ny0Var.c.invalidate();
                break;
            case 2:
                ny0 ny0Var2 = ly0Var.K;
                ny0Var2.P0 = true;
                ny0Var2.b.setTranslationX(ly0Var.getMeasuredWidth());
                ny0Var2.dismiss();
                ny0Var2.c.invalidate();
                break;
            default:
                ny0 ny0Var3 = ly0Var.K;
                ny0Var3.b.setTranslationY(0.0f);
                ny0Var3.b0();
                ny0Var3.k0(ny0Var3.b.getTranslationY());
                ly0Var.invalidate();
                break;
        }
    }
}
