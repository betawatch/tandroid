// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class pl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ om3 c;

    public /* synthetic */ pl3(om3 om3Var, float f, byte b) {
        this.a = b;
        this.c = om3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        om3 om3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                om3Var.x3 = null;
                om3Var.P = false;
                om3Var.R = true;
                om3Var.S = true;
                om3Var.fragmentView.invalidate();
                om3Var.A3 = -(bm.M((om3Var.L ? 81 : 0) + 48) - f);
                om3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    nm3[] nm3VarArr = om3Var.f0;
                    if (i >= nm3VarArr.length) {
                        om3Var.fragmentView.requestLayout();
                        bm3 bm3Var = om3Var.Y;
                        if (bm3Var != null && om3Var.b.f) {
                            bm3Var.r.requestFocus();
                            bm.H3(om3Var.Y.r);
                            break;
                        }
                    } else {
                        nm3 nm3Var = nm3VarArr[i];
                        if (nm3Var != null) {
                            nm3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                om3Var.x3 = null;
                om3Var.Q = 0;
                om3Var.P = true;
                om3Var.A3 = bm.M((om3Var.L ? 81 : 0) + 48) - f;
                om3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    nm3[] nm3VarArr2 = om3Var.f0;
                    if (i2 >= nm3VarArr2.length) {
                        om3Var.F0.l(false, 1.0f);
                        om3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        nm3 nm3Var2 = nm3VarArr2[i2];
                        if (nm3Var2 != null) {
                            nm3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
