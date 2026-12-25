// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class fp3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ eq3 c;

    public /* synthetic */ fp3(eq3 eq3Var, float f, byte b) {
        this.a = b;
        this.c = eq3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        eq3 eq3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                eq3Var.A3 = null;
                eq3Var.S = false;
                eq3Var.U = true;
                eq3Var.V = true;
                eq3Var.fragmentView.invalidate();
                eq3Var.D3 = -(cn.M((eq3Var.O ? 81 : 0) + 48) - f);
                eq3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    dq3[] dq3VarArr = eq3Var.i0;
                    if (i >= dq3VarArr.length) {
                        eq3Var.fragmentView.requestLayout();
                        rp3 rp3Var = eq3Var.b0;
                        if (rp3Var != null && eq3Var.b.f) {
                            rp3Var.r.requestFocus();
                            cn.I3(eq3Var.b0.r);
                            break;
                        }
                    } else {
                        dq3 dq3Var = dq3VarArr[i];
                        if (dq3Var != null) {
                            dq3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                eq3Var.A3 = null;
                eq3Var.T = 0;
                eq3Var.S = true;
                eq3Var.D3 = cn.M((eq3Var.O ? 81 : 0) + 48) - f;
                eq3Var.i0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    dq3[] dq3VarArr2 = eq3Var.i0;
                    if (i2 >= dq3VarArr2.length) {
                        eq3Var.I0.l(false, 1.0f);
                        eq3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        dq3 dq3Var2 = dq3VarArr2[i2];
                        if (dq3Var2 != null) {
                            dq3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
