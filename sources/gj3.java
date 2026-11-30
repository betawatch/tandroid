// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class gj3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ gk3 c;

    public /* synthetic */ gj3(gk3 gk3Var, float f, byte b) {
        this.a = b;
        this.c = gk3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        gk3 gk3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gk3Var.x3 = null;
                gk3Var.P = false;
                gk3Var.R = true;
                gk3Var.S = true;
                gk3Var.fragmentView.invalidate();
                gk3Var.A3 = -(hl.M((gk3Var.L ? 81 : 0) + 48) - f);
                gk3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    fk3[] fk3VarArr = gk3Var.f0;
                    if (i >= fk3VarArr.length) {
                        gk3Var.fragmentView.requestLayout();
                        sj3 sj3Var = gk3Var.Y;
                        if (sj3Var != null && gk3Var.b.f) {
                            sj3Var.r.requestFocus();
                            hl.F3(gk3Var.Y.r);
                            break;
                        }
                    } else {
                        fk3 fk3Var = fk3VarArr[i];
                        if (fk3Var != null) {
                            fk3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                gk3Var.x3 = null;
                gk3Var.Q = 0;
                gk3Var.P = true;
                gk3Var.A3 = hl.M((gk3Var.L ? 81 : 0) + 48) - f;
                gk3Var.f0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    fk3[] fk3VarArr2 = gk3Var.f0;
                    if (i2 >= fk3VarArr2.length) {
                        gk3Var.F0.l(false, 1.0f);
                        gk3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        fk3 fk3Var2 = fk3VarArr2[i2];
                        if (fk3Var2 != null) {
                            fk3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
