// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bk3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ bl3 c;

    public /* synthetic */ bk3(bl3 bl3Var, float f, byte b) {
        this.a = b;
        this.c = bl3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        bl3 bl3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bl3Var.x3 = null;
                bl3Var.P = false;
                bl3Var.R = true;
                bl3Var.S = true;
                bl3Var.fragmentView.invalidate();
                bl3Var.A3 = -(hm.L((bl3Var.L ? 81 : 0) + 48) - f);
                bl3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    al3[] al3VarArr = bl3Var.f0;
                    if (i >= al3VarArr.length) {
                        bl3Var.fragmentView.requestLayout();
                        nk3 nk3Var = bl3Var.Y;
                        if (nk3Var != null && bl3Var.b.f) {
                            nk3Var.r.requestFocus();
                            hm.E3(bl3Var.Y.r);
                            break;
                        }
                    } else {
                        al3 al3Var = al3VarArr[i];
                        if (al3Var != null) {
                            al3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                bl3Var.x3 = null;
                bl3Var.Q = 0;
                bl3Var.P = true;
                bl3Var.A3 = hm.L((bl3Var.L ? 81 : 0) + 48) - f;
                bl3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    al3[] al3VarArr2 = bl3Var.f0;
                    if (i2 >= al3VarArr2.length) {
                        bl3Var.F0.l(false, 1.0f);
                        bl3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        al3 al3Var2 = al3VarArr2[i2];
                        if (al3Var2 != null) {
                            al3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
