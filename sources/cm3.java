// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ zm3 c;

    public /* synthetic */ cm3(zm3 zm3Var, float f, byte b) {
        this.a = b;
        this.c = zm3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        zm3 zm3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zm3Var.A3 = null;
                zm3Var.S = false;
                zm3Var.U = true;
                zm3Var.V = true;
                zm3Var.fragmentView.invalidate();
                zm3Var.D3 = -(nm.M((zm3Var.O ? 81 : 0) + 48) - f);
                zm3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    ym3[] ym3VarArr = zm3Var.i0;
                    if (i >= ym3VarArr.length) {
                        zm3Var.fragmentView.requestLayout();
                        mm3 mm3Var = zm3Var.b0;
                        if (mm3Var != null && zm3Var.b.f) {
                            mm3Var.r.requestFocus();
                            nm.J3(zm3Var.b0.r);
                            break;
                        }
                    } else {
                        ym3 ym3Var = ym3VarArr[i];
                        if (ym3Var != null) {
                            ym3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                zm3Var.A3 = null;
                zm3Var.T = 0;
                zm3Var.S = true;
                zm3Var.D3 = nm.M((zm3Var.O ? 81 : 0) + 48) - f;
                zm3Var.i0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    ym3[] ym3VarArr2 = zm3Var.i0;
                    if (i2 >= ym3VarArr2.length) {
                        zm3Var.I0.l(false, 1.0f);
                        zm3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        ym3 ym3Var2 = ym3VarArr2[i2];
                        if (ym3Var2 != null) {
                            ym3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
