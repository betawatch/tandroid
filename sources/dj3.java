// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dj3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ dk3 c;

    public /* synthetic */ dj3(dk3 dk3Var, float f, byte b) {
        this.a = b;
        this.c = dk3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        dk3 dk3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dk3Var.x3 = null;
                dk3Var.P = false;
                dk3Var.R = true;
                dk3Var.S = true;
                dk3Var.fragmentView.invalidate();
                dk3Var.A3 = -(gl.M((dk3Var.L ? 81 : 0) + 48) - f);
                dk3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    ck3[] ck3VarArr = dk3Var.f0;
                    if (i >= ck3VarArr.length) {
                        dk3Var.fragmentView.requestLayout();
                        qj3 qj3Var = dk3Var.Y;
                        if (qj3Var != null && dk3Var.b.f) {
                            qj3Var.r.requestFocus();
                            gl.F3(dk3Var.Y.r);
                            break;
                        }
                    } else {
                        ck3 ck3Var = ck3VarArr[i];
                        if (ck3Var != null) {
                            ck3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                dk3Var.x3 = null;
                dk3Var.Q = 0;
                dk3Var.P = true;
                dk3Var.A3 = gl.M((dk3Var.L ? 81 : 0) + 48) - f;
                dk3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    ck3[] ck3VarArr2 = dk3Var.f0;
                    if (i2 >= ck3VarArr2.length) {
                        dk3Var.F0.l(false, 1.0f);
                        dk3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        ck3 ck3Var2 = ck3VarArr2[i2];
                        if (ck3Var2 != null) {
                            ck3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
