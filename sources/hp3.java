// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class hp3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ gq3 c;

    public /* synthetic */ hp3(gq3 gq3Var, float f, byte b) {
        this.a = b;
        this.c = gq3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        gq3 gq3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gq3Var.A3 = null;
                gq3Var.S = false;
                gq3Var.U = true;
                gq3Var.V = true;
                gq3Var.fragmentView.invalidate();
                gq3Var.D3 = -(cn.M((gq3Var.O ? 81 : 0) + 48) - f);
                gq3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    fq3[] fq3VarArr = gq3Var.i0;
                    if (i >= fq3VarArr.length) {
                        gq3Var.fragmentView.requestLayout();
                        tp3 tp3Var = gq3Var.b0;
                        if (tp3Var != null && gq3Var.b.f) {
                            tp3Var.r.requestFocus();
                            cn.I3(gq3Var.b0.r);
                            break;
                        }
                    } else {
                        fq3 fq3Var = fq3VarArr[i];
                        if (fq3Var != null) {
                            fq3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                gq3Var.A3 = null;
                gq3Var.T = 0;
                gq3Var.S = true;
                gq3Var.D3 = cn.M((gq3Var.O ? 81 : 0) + 48) - f;
                gq3Var.i0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    fq3[] fq3VarArr2 = gq3Var.i0;
                    if (i2 >= fq3VarArr2.length) {
                        gq3Var.I0.l(false, 1.0f);
                        gq3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        fq3 fq3Var2 = fq3VarArr2[i2];
                        if (fq3Var2 != null) {
                            fq3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
