// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ol3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ nm3 c;

    public /* synthetic */ ol3(nm3 nm3Var, float f, byte b) {
        this.a = b;
        this.c = nm3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        nm3 nm3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nm3Var.x3 = null;
                nm3Var.P = false;
                nm3Var.R = true;
                nm3Var.S = true;
                nm3Var.fragmentView.invalidate();
                nm3Var.A3 = -(bm.M((nm3Var.L ? 81 : 0) + 48) - f);
                nm3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    mm3[] mm3VarArr = nm3Var.f0;
                    if (i >= mm3VarArr.length) {
                        nm3Var.fragmentView.requestLayout();
                        am3 am3Var = nm3Var.Y;
                        if (am3Var != null && nm3Var.b.f) {
                            am3Var.r.requestFocus();
                            bm.H3(nm3Var.Y.r);
                            break;
                        }
                    } else {
                        mm3 mm3Var = mm3VarArr[i];
                        if (mm3Var != null) {
                            mm3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                nm3Var.x3 = null;
                nm3Var.Q = 0;
                nm3Var.P = true;
                nm3Var.A3 = bm.M((nm3Var.L ? 81 : 0) + 48) - f;
                nm3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    mm3[] mm3VarArr2 = nm3Var.f0;
                    if (i2 >= mm3VarArr2.length) {
                        nm3Var.F0.l(false, 1.0f);
                        nm3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        mm3 mm3Var2 = mm3VarArr2[i2];
                        if (mm3Var2 != null) {
                            mm3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
