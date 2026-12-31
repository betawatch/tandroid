// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class nk3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ jl3 c;

    public /* synthetic */ nk3(jl3 jl3Var, float f, byte b) {
        this.a = b;
        this.c = jl3Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 0;
        jl3 jl3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jl3Var.A3 = null;
                jl3Var.S = false;
                jl3Var.U = true;
                jl3Var.V = true;
                jl3Var.fragmentView.invalidate();
                jl3Var.D3 = -(pm.M((jl3Var.O ? 81 : 0) + 48) - f);
                jl3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    il3[] il3VarArr = jl3Var.i0;
                    if (i >= il3VarArr.length) {
                        jl3Var.fragmentView.requestLayout();
                        xk3 xk3Var = jl3Var.b0;
                        if (xk3Var != null && jl3Var.b.f) {
                            xk3Var.r.requestFocus();
                            pm.J3(jl3Var.b0.r);
                            break;
                        }
                    } else {
                        il3 il3Var = il3VarArr[i];
                        if (il3Var != null) {
                            il3Var.a.requestLayout();
                        }
                        i++;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                jl3Var.A3 = null;
                jl3Var.T = 0;
                jl3Var.S = true;
                jl3Var.D3 = pm.M((jl3Var.O ? 81 : 0) + 48) - f;
                jl3Var.i0[0].setTranslationY(0.0f);
                int i2 = 0;
                while (true) {
                    il3[] il3VarArr2 = jl3Var.i0;
                    if (i2 >= il3VarArr2.length) {
                        jl3Var.I0.l(false, 1.0f);
                        jl3Var.fragmentView.requestLayout();
                        break;
                    } else {
                        il3 il3Var2 = il3VarArr2[i2];
                        if (il3Var2 != null) {
                            il3Var2.a.requestLayout();
                        }
                        i2++;
                    }
                }
        }
    }
}
