// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ bm3 c;

    public /* synthetic */ cl3(bm3 bm3Var, float f, byte b) {
        this.a = b;
        this.c = bm3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        bm3 bm3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bm3Var.x3 = null;
                bm3Var.P = false;
                bm3Var.R = true;
                bm3Var.S = true;
                bm3Var.fragmentView.invalidate();
                bm3Var.A3 = -(bm.M((bm3Var.L ? 81 : 0) + 48) - f);
                bm3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    am3[] am3VarArr = bm3Var.f0;
                    if (i >= am3VarArr.length) {
                        bm3Var.fragmentView.requestLayout();
                        ol3 ol3Var = bm3Var.Y;
                        if (ol3Var != null && bm3Var.b.f) {
                            ol3Var.r.requestFocus();
                            bm.H3(bm3Var.Y.r);
                            break;
                        }
                    } else {
                        am3 am3Var = am3VarArr[i];
                        if (am3Var != null) {
                            am3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                bm3Var.x3 = null;
                bm3Var.Q = 0;
                bm3Var.P = true;
                bm3Var.A3 = bm.M((bm3Var.L ? 81 : 0) + 48) - f;
                bm3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    am3[] am3VarArr2 = bm3Var.f0;
                    if (i2 >= am3VarArr2.length) {
                        bm3Var.F0.l(false, 1.0f);
                        bm3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        am3 am3Var2 = am3VarArr2[i2];
                        if (am3Var2 != null) {
                            am3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
