// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class sk3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ rl3 c;

    public /* synthetic */ sk3(rl3 rl3Var, float f, byte b) {
        this.a = b;
        this.c = rl3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        rl3 rl3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rl3Var.x3 = null;
                rl3Var.P = false;
                rl3Var.R = true;
                rl3Var.S = true;
                rl3Var.fragmentView.invalidate();
                rl3Var.A3 = -(ol.M((rl3Var.L ? 81 : 0) + 48) - f);
                rl3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    ql3[] ql3VarArr = rl3Var.f0;
                    if (i >= ql3VarArr.length) {
                        rl3Var.fragmentView.requestLayout();
                        el3 el3Var = rl3Var.Y;
                        if (el3Var != null && rl3Var.b.f) {
                            el3Var.r.requestFocus();
                            ol.F3(rl3Var.Y.r);
                            break;
                        }
                    } else {
                        ql3 ql3Var = ql3VarArr[i];
                        if (ql3Var != null) {
                            ql3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                rl3Var.x3 = null;
                rl3Var.Q = 0;
                rl3Var.P = true;
                rl3Var.A3 = ol.M((rl3Var.L ? 81 : 0) + 48) - f;
                rl3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    ql3[] ql3VarArr2 = rl3Var.f0;
                    if (i2 >= ql3VarArr2.length) {
                        rl3Var.F0.l(false, 1.0f);
                        rl3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        ql3 ql3Var2 = ql3VarArr2[i2];
                        if (ql3Var2 != null) {
                            ql3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
