// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class bl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ am3 c;

    public /* synthetic */ bl3(am3 am3Var, float f, byte b) {
        this.a = b;
        this.c = am3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        am3 am3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                am3Var.x3 = null;
                am3Var.P = false;
                am3Var.R = true;
                am3Var.S = true;
                am3Var.fragmentView.invalidate();
                am3Var.A3 = -(am.M((am3Var.L ? 81 : 0) + 48) - f);
                am3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    zl3[] zl3VarArr = am3Var.f0;
                    if (i >= zl3VarArr.length) {
                        am3Var.fragmentView.requestLayout();
                        nl3 nl3Var = am3Var.Y;
                        if (nl3Var != null && am3Var.b.f) {
                            nl3Var.r.requestFocus();
                            am.H3(am3Var.Y.r);
                            break;
                        }
                    } else {
                        zl3 zl3Var = zl3VarArr[i];
                        if (zl3Var != null) {
                            zl3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                am3Var.x3 = null;
                am3Var.Q = 0;
                am3Var.P = true;
                am3Var.A3 = am.M((am3Var.L ? 81 : 0) + 48) - f;
                am3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    zl3[] zl3VarArr2 = am3Var.f0;
                    if (i2 >= zl3VarArr2.length) {
                        am3Var.F0.l(false, 1.0f);
                        am3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        zl3 zl3Var2 = zl3VarArr2[i2];
                        if (zl3Var2 != null) {
                            zl3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
