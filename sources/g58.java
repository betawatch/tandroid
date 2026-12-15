// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s58 b;

    public /* synthetic */ g58(s58 s58Var, byte b) {
        this.a = b;
        this.b = s58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s58 s58Var = this.b;
        switch (b) {
            case 0:
                s58Var.C1 = 0.0f;
                s58Var.A1.setAlpha(1.0f);
                s58Var.A1.setVisibility(8);
                s58Var.A1.k();
                break;
            case 1:
                s58Var.U1.setTranslationY(0.0f);
                break;
            default:
                s58Var.X1 = false;
                s58Var.U1.setTranslationY(0.0f);
                s58Var.n0();
                break;
        }
    }
}
