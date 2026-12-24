// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f01 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g01 b;

    public /* synthetic */ f01(g01 g01Var, byte b) {
        this.a = b;
        this.b = g01Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g01 g01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = g01Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g01Var.h = null;
                }
                j38.e().k(j38.m1, 512);
                break;
            case 1:
                g01Var.H = 0.0f;
                i01 i01Var = g01Var.K;
                i01Var.b.setTranslationX(0.0f);
                i01Var.c.invalidate();
                break;
            case 2:
                i01 i01Var2 = g01Var.K;
                i01Var2.P0 = true;
                i01Var2.b.setTranslationX(g01Var.getMeasuredWidth());
                i01Var2.dismiss();
                i01Var2.c.invalidate();
                break;
            default:
                i01 i01Var3 = g01Var.K;
                i01Var3.b.setTranslationY(0.0f);
                i01Var3.b0();
                i01Var3.j0(i01Var3.b.getTranslationY());
                g01Var.invalidate();
                break;
        }
    }
}
