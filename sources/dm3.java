// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ an3 c;

    public /* synthetic */ dm3(an3 an3Var, float f, byte b) {
        this.a = b;
        this.c = an3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        an3 an3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                an3Var.A3 = null;
                an3Var.S = false;
                an3Var.U = true;
                an3Var.V = true;
                an3Var.fragmentView.invalidate();
                an3Var.D3 = -(nm.M((an3Var.O ? 81 : 0) + 48) - f);
                an3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    zm3[] zm3VarArr = an3Var.i0;
                    if (i >= zm3VarArr.length) {
                        an3Var.fragmentView.requestLayout();
                        nm3 nm3Var = an3Var.b0;
                        if (nm3Var != null && an3Var.b.f) {
                            nm3Var.r.requestFocus();
                            nm.J3(an3Var.b0.r);
                            break;
                        }
                    } else {
                        zm3 zm3Var = zm3VarArr[i];
                        if (zm3Var != null) {
                            zm3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                an3Var.A3 = null;
                an3Var.T = 0;
                an3Var.S = true;
                an3Var.D3 = nm.M((an3Var.O ? 81 : 0) + 48) - f;
                an3Var.i0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    zm3[] zm3VarArr2 = an3Var.i0;
                    if (i2 >= zm3VarArr2.length) {
                        an3Var.I0.l(false, 1.0f);
                        an3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        zm3 zm3Var2 = zm3VarArr2[i2];
                        if (zm3Var2 != null) {
                            zm3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
