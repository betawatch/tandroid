// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hj3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ dk3 c;

    public /* synthetic */ hj3(dk3 dk3Var, float f, byte b) {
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
                dk3Var.A3 = null;
                dk3Var.S = false;
                dk3Var.U = true;
                dk3Var.V = true;
                dk3Var.fragmentView.invalidate();
                dk3Var.D3 = -(pm.M((dk3Var.O ? 81 : 0) + 48) - f);
                dk3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    ck3[] ck3VarArr = dk3Var.i0;
                    if (i >= ck3VarArr.length) {
                        dk3Var.fragmentView.requestLayout();
                        rj3 rj3Var = dk3Var.b0;
                        if (rj3Var != null && dk3Var.b.f) {
                            rj3Var.r.requestFocus();
                            pm.J3(dk3Var.b0.r);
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
                dk3Var.A3 = null;
                dk3Var.T = 0;
                dk3Var.S = true;
                dk3Var.D3 = pm.M((dk3Var.O ? 81 : 0) + 48) - f;
                dk3Var.i0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    ck3[] ck3VarArr2 = dk3Var.i0;
                    if (i2 >= ck3VarArr2.length) {
                        dk3Var.I0.l(false, 1.0f);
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
